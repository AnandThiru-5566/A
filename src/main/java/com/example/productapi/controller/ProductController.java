package com.example.productapi.controller;

import com.example.productapi.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ProductController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Product API deployed using Jenkins, Docker, and Kubernetes!";
    }

    @GetMapping("/products")
    public List<Product> getProducts() {
        return Arrays.asList(
                new Product(1, "Laptop", 55000),
                new Product(2, "Mouse", 800),
                new Product(3, "Keyboard", 1500)
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> map = new HashMap<>();
        map.put("status", "UP");
        map.put("service", "product-api");
        return map;
    }
}