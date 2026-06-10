package com.productmanagement.repository;

import com.productmanagement.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository layer for Product entity.
 * Extends JpaRepository for built-in CRUD operations.
 * Custom query methods use Spring Data JPA method naming convention.
 *
 * @author Gonuguntala Jaikar Ramu
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Find products by category (case-insensitive)
    List<Product> findByCategoryIgnoreCase(String category);

    // Search products by name containing keyword (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // Find products with price between min and max
    List<Product> findByPriceBetween(double minPrice, double maxPrice);

    // Find products with price less than or equal to given value
    List<Product> findByPriceLessThanEqual(double price);
}
