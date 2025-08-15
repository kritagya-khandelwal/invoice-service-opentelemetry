package poc.otel.invoice_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class InvoiceServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InvoiceServiceApplication.class, args);
	}

	@Bean
	public RestTemplate restTemplate(RestTemplateBuilder restTemplateBuilder, @Value("${order.service.base-url}") String baseUrl) {
		return restTemplateBuilder.rootUri(baseUrl).build();
	}

	@Bean
	public WebClient webClient(WebClient.Builder webClientBuilder, @Value("${order.service.base-url}") String baseUrl) {
		return webClientBuilder.baseUrl(baseUrl).build();
	}

}
