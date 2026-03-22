package ap1.jesussanchez.service;

import ap1.jesussanchez.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    Flux<Product> findAll();

    Mono<Product> findById(Long id);

    Mono<Product> save(Product product);

    Mono<Product> update(Long id, Product product);

    Mono<Product> disable(Long id);

    Mono<Product> enable(Long id);
}
