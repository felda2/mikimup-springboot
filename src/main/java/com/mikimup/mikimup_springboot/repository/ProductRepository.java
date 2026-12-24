package com.mikimup.mikimup_springboot.repository;

import com.mikimup.mikimup_springboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}