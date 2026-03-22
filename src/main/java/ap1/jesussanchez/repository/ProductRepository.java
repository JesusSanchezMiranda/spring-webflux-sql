package ap1.jesussanchez.repository;


import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import ap1.jesussanchez.model.Product;

public interface ProductRepository extends ReactiveCrudRepository<Product, Long>{
    
}
