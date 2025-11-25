package com.example.ecommerce.controller;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, 
                           @RequestParam(defaultValue = "1") Integer quantity) {
        cartService.addToCart(productId, quantity);
        return "redirect:/";
    }
    
    @GetMapping
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("total", cartService.getTotal());
        model.addAttribute("cartSize", cartService.getCartItems().size());
        return "cart";
    }
    
    @PostMapping("/remove")
    public String removeFromCart(@RequestParam Long productId) {
        cartService.removeFromCart(productId);
        return "redirect:/cart";
    }
    
    @PostMapping("/update")
    public String updateQuantity(@RequestParam Long productId, 
                                @RequestParam Integer quantity) {
        if (quantity > 0) {
            cartService.updateQuantity(productId, quantity);
        }
        return "redirect:/cart";
    }
    
    @PostMapping("/checkout")
    public String checkout(@RequestParam String customerName,
                          @RequestParam String customerEmail,
                          Model model) {
        Order order = cartService.checkout(customerName, customerEmail);
        model.addAttribute("order", order);
        return "order-success";
    }
}