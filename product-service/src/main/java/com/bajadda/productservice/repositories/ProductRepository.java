package com.bajadda.productservice.repositories;

import com.bajadda.productservice.entities.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product,String> {}
