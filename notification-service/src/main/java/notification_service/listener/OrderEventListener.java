package notification_service.listener;

import notification_service.config.RabbitConfig;
import notification_service.event.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    private static final Logger log = LoggerFactory.getLogger(OrderEventListener.class);

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void handle(OrderEvent event) {
        log.info("NOTIFICATION [{}] order #{}: {} x {} (product {}), total {}",
                event.type(), event.orderId(), event.quantity(), event.sku(),
                event.productId(), event.totalPrice());
    }
}