package poc.otel.invoice_service.invoice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import poc.otel.invoice_service.order.Order;
import poc.otel.invoice_service.order.OrderServiceClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/invoices")
@RequiredArgsConstructor
@Slf4j
public class InvoiceController {

  private final OrderServiceClient orderServiceClient;

  @GetMapping(value = "/non-reactive/{id}")
  public Invoice getInvoice(@PathVariable Long id) {
    Order order = orderServiceClient.getOrder(id);
    log.info("invoice saved!");
    return new Invoice(order.id(), order.orderDate(), order.totalAmount());
  }

  @GetMapping(value = "/reactive/{id}")
  public Mono<Invoice> getInvoiceReactive(@PathVariable Long id) {
    return orderServiceClient.getReactiveOrder(id)
      .doOnError(ex-> {
        log.error("Reactive Error: " + ex.getMessage(), ex);
      })
      .onErrorResume(Mono::error)
      .map(order -> new Invoice(order.id(), order.orderDate(), order.totalAmount()));
  }

  @ExceptionHandler(value = {RuntimeException.class})
  protected ResponseEntity<String> handleConflict(RuntimeException ex) {
    log.error("Error: " + ex.getMessage(), ex);
    return ResponseEntity.internalServerError().body(ex.getMessage());
  }

}
