package notification_service.event;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderEvent(
        String type,
        Long orderId,
        Long productId,
        String sku,
        int quantity,
        BigDecimal totalPrice,
        Instant occurredAt) {
}