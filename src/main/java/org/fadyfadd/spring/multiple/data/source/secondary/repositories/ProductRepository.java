package org.fadyfadd.spring.multiple.data.source.secondary.repositories;

 import org.fadyfadd.spring.multiple.data.source.secondary.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository  extends JpaRepository<Product, Long> {
}
