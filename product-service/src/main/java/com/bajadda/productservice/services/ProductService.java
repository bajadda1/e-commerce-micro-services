package com.bajadda.productservice.services;

import com.bajadda.productservice.dto.ProductRequest;
import com.bajadda.productservice.dto.ProductResponse;
import com.bajadda.productservice.entities.Product;
import com.bajadda.productservice.repositories.ProductRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
  private final ProductRepository productRepository;

  public ProductResponse createProduct(ProductRequest productRequest) {
    log.info("Creating product: {}", productRequest);
    Product product =
        Product.builder()
            .name(productRequest.name())
            .description(productRequest.description())
            .price(productRequest.price())
            .build();
    Product p =this.productRepository.save(product);
    log.info("Product created with id: {}", p.getId());
    return new ProductResponse(p.getId(), p.getName(), p.getDescription(), p.getPrice());
  }

  public List<ProductResponse> getAllProducts() {
    log.info("Fetching all products");
    List<Product> products = this.productRepository.findAll();
    log.info("Fetched {} products", products.size());
    return products.stream().map(p->
        new ProductResponse(p.getId(), p.getName(), p.getDescription(), p.getPrice())
    ).toList();
  }
}
