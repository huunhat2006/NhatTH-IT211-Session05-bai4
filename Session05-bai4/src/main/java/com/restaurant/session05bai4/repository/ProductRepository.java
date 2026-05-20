package com.restaurant.session05bai4.repository;

import com.restaurant.session05bai4.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}