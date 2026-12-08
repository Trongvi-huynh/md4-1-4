package com.example.product_management.service;

import com.example.product_management.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = List.of(
            new Product(1L, "Ban phim co", 1200000.0),
            new Product(2L, "Chuot khong day", 650000.0),
            new Product(3L, "Man hinh 24 inch", 3500000.0)
    );

    public List<Product> getAllProducts() {
        return products;
    }
}
