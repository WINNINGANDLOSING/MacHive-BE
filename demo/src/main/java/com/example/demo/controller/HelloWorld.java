package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.CrossOrigin;


@CrossOrigin(origins = "http://localhost:3000") 
@RestController
public class HelloWorld {
    @GetMapping("/name")
    public String getHello() {
        return "hello world changed";
    }
    @GetMapping("/rep") // route
    public String getMethodName(@RequestParam String name) {
        return "Hello my name is changed:" + name;
        }
    
}


