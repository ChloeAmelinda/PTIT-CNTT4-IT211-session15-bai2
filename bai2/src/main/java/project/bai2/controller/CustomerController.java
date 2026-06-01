package project.bai2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CustomerController {
    @GetMapping("/auth/login")
    public String login() {
        return "Login successful";
    }
    @GetMapping("/auth/register")
    public String register() {
        return "Register successful";
    }
    @GetMapping("/customer")
    public String getCustomer() {
        return "Customer information";
    }
    @GetMapping("/services")
    public String getServices() {
        return "Services information";

    }
}
