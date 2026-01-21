package com.example.SpringSecurityp02.Controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String welcome(){
        return " hello sir welcome to our home ";
    }

    @GetMapping("/user")
    public String User(){
        return " hello user";
    }

//    @PreAuthorize(//)// Admin
    @GetMapping("/admin")
    public String admin(){
        return " hello admin";
    }

}
