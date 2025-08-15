package poc.otel.invoice_service.order;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class OrderServiceClient {

    private final RestTemplate restTemplate;
    private final WebClient webClient;

    public Order getOrder(Long id) {
      return this.restTemplate
        .getForObject("/orders/" + id, Order.class);
    }

    public Mono<Order> getReactiveOrder(Long id) {
      return this.webClient.get()
        .uri("/orders/" + id)
        .retrieve()
        .bodyToMono(Order.class);
    }

}
