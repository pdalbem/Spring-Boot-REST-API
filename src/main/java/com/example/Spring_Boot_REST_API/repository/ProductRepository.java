package com.example.Spring_Boot_REST_API.repository;

import com.example.Spring_Boot_REST_API.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
