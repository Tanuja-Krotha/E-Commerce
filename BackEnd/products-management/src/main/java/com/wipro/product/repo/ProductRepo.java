package com.wipro.product.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.product.entity.Product;
@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);

    // Search by name containing text (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Combined filter (both category and name)
    List<Product> findByCategoryAndNameContainingIgnoreCase(String category, String name);
}
