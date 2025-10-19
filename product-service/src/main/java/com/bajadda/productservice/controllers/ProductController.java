package com.bajadda.productservice.controllers;

import com.bajadda.productservice.dto.ProductRequest;
import com.bajadda.productservice.dto.ProductResponse;
import com.bajadda.productservice.entities.Product;
import com.bajadda.productservice.services.ProductService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/products")
@RequiredArgsConstructor
public class ProductController {
  private final ProductService productService;

  @PostMapping
  public ProductResponse createProduct(@RequestBody ProductRequest productRequest) {
    return this.productService.createProduct(productRequest);
  }

  @GetMapping
  public List<ProductResponse> getAllProducts() {
    return this.productService.getAllProducts();
  }
}
