package com.productmanagement.controller;

import com.productmanagement.model.Product;
import com.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Product Management APIs.
 * Base URL: /api/products
 *
 * Endpoints:
 * POST   /api/products              - Create product
 * GET    /api/products              - Get all products
 * GET    /api/products/{id}         - Get product by ID
 * PUT    /api/products/{id}         - Update product
 * DELETE /api/products/{id}         - Delete product
 * GET    /api/products/search?name= - Search by name
 * GET    /api/products/category/{c} - Filter by category
 * GET    /api/products/price?min=&max= - Filter by price range
 *
 * @author Gonuguntala Jaikar Ramu
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ======================== CRUD Endpoints ========================

    /**
     * POST /api/products
     * Create a new product.
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product created = productService.createProduct(product);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    /**
     * GET /api/products
     * Get all products.
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/products/{id}
     * Get a product by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    /**
     * PUT /api/products/{id}
     * Update an existing product.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Product updated = productService.updateProduct(id, productDetails);
        return ResponseEntity.ok(updated);
    }

    /**
     * DELETE /api/products/{id}
     * Delete a product.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully. ID: " + id);
    }

    // ======================== Search / Filter Endpoints ========================

    /**
     * GET /api/products/search?name=keyword
     * Search products by name.
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchByName(@RequestParam String name) {
        List<Product> products = productService.searchByName(name);
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/products/category/{category}
     * Filter products by category.
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        List<Product> products = productService.getByCategory(category);
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/products/price?min=100&max=500
     * Filter products by price range.
     */
    @GetMapping("/price")
    public ResponseEntity<List<Product>> getByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {
        List<Product> products = productService.getByPriceRange(min, max);
        return ResponseEntity.ok(products);
    }
}
