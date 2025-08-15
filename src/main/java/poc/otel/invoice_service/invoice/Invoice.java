package poc.otel.invoice_service.invoice;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public record Invoice(Long id, ZonedDateTime orderDate, BigDecimal totalAmount) {
}
