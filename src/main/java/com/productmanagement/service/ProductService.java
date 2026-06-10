package com.productmanagement.service;

import com.productmanagement.exception.ResourceNotFoundException;
import com.productmanagement.model.Product;
import com.productmanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for Product Management.
 * Contains business logic and interacts with the repository layer.
 *
 * @author Gonuguntala Jaikar Ramu
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // ======================== CRUD Operations ========================

    /**
     * Create a new product.
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    /**
     * Get all products.
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Get a product by ID.
     */
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
    }

    /**
     * Update an existing product.
     */
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);

        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setCategory(productDetails.getCategory());
        product.setQuantity(productDetails.getQuantity());

        return productRepository.save(product);
    }

    /**
     * Delete a product by ID.
     */
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    // ======================== Search / Filter ========================

    /**
     * Search products by name keyword.
     */
    public List<Product> searchByName(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }

    /**
     * Filter products by category.
     */
    public List<Product> getByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    /**
     * Filter products by price range.
     */
    public List<Product> getByPriceRange(double minPrice, double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    /**
     * Get products under a certain price.
     */
    public List<Product> getByMaxPrice(double maxPrice) {
        return productRepository.findByPriceLessThanEqual(maxPrice);
    }
}
