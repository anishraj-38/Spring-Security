package com.example.security;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class security {

    @GetMapping("/Hello")
    public String Hello() {
        return "Hello";
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/User")
    public String UserEndPoints() {
        return "User";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/Admin")
    public String AdminEndPoints() {
        return "Admin";

    }

}
