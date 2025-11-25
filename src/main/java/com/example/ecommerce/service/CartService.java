package com.example.ecommerce.service;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@SessionScope
public class CartService {
    
    private List<CartItem> cartItems = new ArrayList<>();
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private OrderRepository orderRepository;
    
    public void addToCart(Long productId, Integer quantity) {
        Optional<Product> productOpt = productService.getProductById(productId);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            
            // Check if product already in cart
            Optional<CartItem> existingItem = cartItems.stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();
            
            if (existingItem.isPresent()) {
                // Update quantity
                CartItem item = existingItem.get();
                item.setQuantity(item.getQuantity() + quantity);
            } else {
                // Add new item
                cartItems.add(new CartItem(product, quantity));
            }
        }
    }
    
    public void removeFromCart(Long productId) {
        cartItems.removeIf(item -> item.getProduct().getId().equals(productId));
    }
    
    public void updateQuantity(Long productId, Integer quantity) {
        cartItems.stream()
            .filter(item -> item.getProduct().getId().equals(productId))
            .findFirst()
            .ifPresent(item -> item.setQuantity(quantity));
    }
    
    public List<CartItem> getCartItems() {
        return cartItems;
    }
    
    public Double getTotal() {
        return cartItems.stream()
            .mapToDouble(CartItem::getSubtotal)
            .sum();
    }
    
    public void clearCart() {
        cartItems.clear();
    }
    
    public Order checkout(String customerName, String customerEmail) {
        // Create order items string (simplified JSON)
        StringBuilder itemsBuilder = new StringBuilder("[");
        for (int i = 0; i < cartItems.size(); i++) {
            CartItem item = cartItems.get(i);
            itemsBuilder.append("{\"product\":\"")
                .append(item.getProduct().getName())
                .append("\",\"quantity\":")
                .append(item.getQuantity())
                .append(",\"price\":")
                .append(item.getProduct().getPrice())
                .append("}");
            if (i < cartItems.size() - 1) {
                itemsBuilder.append(",");
            }
        }
        itemsBuilder.append("]");
        
        Order order = new Order(customerName, customerEmail, getTotal(), itemsBuilder.toString());
        Order savedOrder = orderRepository.save(order);
        
        clearCart();
        return savedOrder;
    }
}