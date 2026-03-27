package com.example.product.controller;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> byCategory(@PathVariable String category) {
        List<Product> products = repo.findByCategory(category);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Product>> byPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<Product> products = repo.findByPriceBetween(min, max);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> sortedByPrice() {
        List<Product> products = repo.findAllOrderByPriceAsc();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/expensive/{price}")
    public ResponseEntity<List<Product>> expensive(@PathVariable Double price) {
        List<Product> products = repo.findProductsAbovePrice(price);
        return ResponseEntity.ok(products);
    }

}
