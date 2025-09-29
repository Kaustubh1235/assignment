package com.example.product_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    // A hardcoded list of products to act as our "database"
    private final List<Product> productList = Arrays.asList(
            new Product(1L, "Laptop", 1200.00),
            new Product(2L, "Mouse", 25.50),
            new Product(3L, "Keyboard", 75.00)
    );

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        // Find the product by its ID from our list
        return productList.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null); // Return null if not found
    }
}