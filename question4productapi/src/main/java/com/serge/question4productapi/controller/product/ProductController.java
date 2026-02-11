package com.serge.question4productapi.controller.product; 

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.serge.question4productapi.model.product.Product;



@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final List<Product> products = new ArrayList<>();

    public ProductController() {
        
        products.add(new Product(1L, "iPhone 15", "Latest Apple smartphone", 999.99, "Electronics", 15, "Apple"));
        products.add(new Product(2L, "Galaxy S23", "Flagship Samsung phone", 849.00, "Electronics", 8, "Samsung"));
        products.add(new Product(3L, "MacBook Pro", "Powerful laptop for pros", 1999.00, "Computers", 5, "Apple"));
        products.add(new Product(4L, "Dell XPS 13", "Ultra-thin windows laptop", 1200.00, "Computers", 0, "Dell"));
        products.add(new Product(5L, "AirPods Pro", "Noise canceling earbuds", 249.00, "Accessories", 20, "Apple"));
        products.add(new Product(6L, "Sony WH-1000XM5", "Top tier headphones", 350.00, "Accessories", 12, "Sony"));
        products.add(new Product(7L, "Logitech MX Master", "Wireless office mouse", 99.00, "Accessories", 30, "Logitech"));
        products.add(new Product(8L, "Kindle Paperwhite", "Best e-reader", 139.00, "Electronics", 10, "Amazon"));
        products.add(new Product(9L, "PlayStation 5", "Next-gen gaming console", 499.00, "Gaming", 3, "Sony"));
        products.add(new Product(10L, "Nintendo Switch", "Hybrid gaming console", 299.00, "Gaming", 7, "Nintendo"));
    }

    
    @GetMapping
    public List<Product> getAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int limit) {
        return products.stream()
                .skip((long) page * limit)
                .limit(limit)
                .collect(Collectors.toList());
    }

    
    @GetMapping("/{productId}")
    public ResponseEntity<Product> getById(@PathVariable Long productId) {
        return products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

   
    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword) {
        String kw = keyword.toLowerCase();
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(kw) || p.getDescription().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }

    
    @GetMapping("/price-range")
    public List<Product> filterPrice(@RequestParam Double min, @RequestParam Double max) {
        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }

    
    @GetMapping("/in-stock")
    public List<Product> getInStock() {
        return products.stream()
                .filter(p -> p.getStockQuantity() > 0)
                .collect(Collectors.toList());
    }

    
    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId, @RequestParam int quantity) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setStockQuantity(quantity);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product product) {
        products.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }
    
@PutMapping("/{productId}")
public ResponseEntity<Product> updateProduct(@PathVariable Long productId, @RequestBody Product updatedProduct) {
    for (Product p : products) {
        if (p.getProductId().equals(productId)) {
         
            p.setName(updatedProduct.getName());
            p.setDescription(updatedProduct.getDescription());
            p.setPrice(updatedProduct.getPrice());
            p.setCategory(updatedProduct.getCategory());
            p.setStockQuantity(updatedProduct.getStockQuantity());
            p.setBrand(updatedProduct.getBrand());
            
            return ResponseEntity.ok(p); 
        }
    }
    return ResponseEntity.notFound().build(); 
}
@DeleteMapping("/{productId}")
public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
 
    boolean removed = products.removeIf(p -> p.getProductId().equals(productId));
    
    if (removed) {
       
        return ResponseEntity.noContent().build(); 
    } else {
        
        return ResponseEntity.notFound().build();
    }
}
}