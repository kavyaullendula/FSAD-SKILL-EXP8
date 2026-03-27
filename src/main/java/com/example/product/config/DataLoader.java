package com.example.product.config;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Laptop A","Electronics", 1200.0));
            repo.save(new Product("Phone X","Electronics", 799.0));
            repo.save(new Product("Office Chair","Furniture", 150.0));
            repo.save(new Product("Coffee","Groceries", 12.5));
            repo.save(new Product("Desk","Furniture", 320.0));
            repo.save(new Product("Headphones","Electronics", 199.99));
        };
    }
}
