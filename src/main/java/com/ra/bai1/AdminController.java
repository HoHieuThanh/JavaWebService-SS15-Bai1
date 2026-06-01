package com.ra.bai1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/")
    public String home() {
        return "Welcome to SmartRetail Hub Homepage";
    }

    @GetMapping("/public/products")
    public String products() {
        return "List of public products";
    }

    @GetMapping("/admin/orders")
    public String orders() {
        return "List of all orders (ADMIN only)";
    }

    @GetMapping("/user/profile")
    public String profile() {
        return "User Profile Page";
    }
}
