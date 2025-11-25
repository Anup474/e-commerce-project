package com.example.ecommerce.service;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    
    // Initialize with sample data
    @PostConstruct
    public void init() {
        if (productRepository.count() == 0) {
            // Electronics
            productRepository.save(new Product("MacBook Pro", "Apple M3 chip, 16GB RAM, 512GB SSD", 1999.99, 10, "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=300&h=200&fit=crop"));
            productRepository.save(new Product("iPhone 15 Pro", "Latest flagship smartphone with A17 Pro", 1099.99, 25, "https://images.unsplash.com/photo-1592286927505-2fd0ab7e3b01?w=300&h=200&fit=crop"));
            productRepository.save(new Product("Sony WH-1000XM5", "Premium wireless noise-canceling headphones", 349.99, 30, "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=300&h=200&fit=crop"));
            productRepository.save(new Product("Apple Watch Ultra", "Advanced fitness and adventure smartwatch", 799.99, 15, "https://images.unsplash.com/photo-1579586337278-3befd40fd17a?w=300&h=200&fit=crop"));
            
            // Computers & Tablets
            productRepository.save(new Product("iPad Air", "10.9-inch Liquid Retina display, M1 chip", 599.99, 20, "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=300&h=200&fit=crop"));
            productRepository.save(new Product("Dell XPS 15", "Intel i7, 32GB RAM, RTX 4050", 1799.99, 8, "https://images.unsplash.com/photo-1593642632823-8f785ba67e45?w=300&h=200&fit=crop"));
            productRepository.save(new Product("Samsung Galaxy Tab S9", "11-inch AMOLED display tablet", 649.99, 18, "https://images.unsplash.com/photo-1561154464-82e9adf32764?w=300&h=200&fit=crop"));
            productRepository.save(new Product("Gaming Desktop PC", "RTX 4080, AMD Ryzen 9, 64GB RAM", 2499.99, 5, "https://images.unsplash.com/photo-1587202372634-32705e3bf49c?w=300&h=200&fit=crop"));
            
            // Audio & Accessories
            productRepository.save(new Product("AirPods Pro", "Active noise cancellation wireless earbuds", 249.99, 40, "https://images.unsplash.com/photo-1606841837239-c5a1a4a07af7?w=300&h=200&fit=crop"));
            productRepository.save(new Product("JBL Flip 6", "Portable Bluetooth speaker", 129.99, 35, "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=300&h=200&fit=crop"));
            productRepository.save(new Product("Logitech MX Master 3", "Advanced wireless mouse", 99.99, 50, "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=300&h=200&fit=crop"));
            productRepository.save(new Product("Mechanical Keyboard", "RGB backlit gaming keyboard", 159.99, 25, "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=300&h=200&fit=crop"));
            
            // Cameras & Photography
            productRepository.save(new Product("Canon EOS R6", "Full-frame mirrorless camera", 2499.99, 6, "https://images.unsplash.com/photo-1502920917128-1aa500764cbd?w=300&h=200&fit=crop"));
            productRepository.save(new Product("GoPro Hero 12", "4K action camera with stabilization", 449.99, 22, "https://images.unsplash.com/photo-1606986628755-e7c5b6c6e1f1?w=300&h=200&fit=crop"));
            productRepository.save(new Product("DJI Mini 3 Pro", "Compact foldable drone with 4K camera", 759.99, 12, "https://images.unsplash.com/photo-1473968512647-3e447244af8f?w=300&h=200&fit=crop"));
            productRepository.save(new Product("Ring Light", "18-inch LED ring light for photography", 89.99, 45, "https://images.unsplash.com/photo-1516975080664-ed2fc6a32937?w=300&h=200&fit=crop"));
        }
    }
}