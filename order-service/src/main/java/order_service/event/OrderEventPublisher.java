package order_service.event;

import order_service.config.RabbitConfig;
import order_service.entity.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class OrderEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(OrderEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;

    public OrderEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void orderCreated(Order order) {
        publish("order.created", "ORDER_CREATED", order);
    }

    public void orderCancelled(Order order) {
        publish("order.cancelled", "ORDER_CANCELLED", order);
    }

    private void publish(String routingKey, String type, Order order) {
        OrderEvent event = new OrderEvent(type, order.getId(), order.getProductId(), order.getSku(),
                order.getQuantity(), order.getTotalPrice(), Instant.now());
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, routingKey, event);
        } catch (AmqpException e) {
            log.error("Could not publish {} for order {}", type, order.getId(), e);
        }
    }
}