package com.example.productservice;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * This is the model for a Product.
 * The Lombok annotations (@Data, etc.) automatically create the constructors,
 * getters, and setters for you.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private Long id;
    private String name;
    private double price;

}