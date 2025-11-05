package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/welcome/{name}")
    public Map<String, String> welcome(@PathVariable String name) {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Welcome " + name + "!");
        response.put("status", "success");
        return response;
    }

    @GetMapping("/info")
    public Map<String, Object> getInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("application", "Demo Spring Boot App");
        info.put("version", "1.0.0");
        info.put("java", System.getProperty("java.version"));
        info.put("os", System.getProperty("os.name"));
        return info;
    }

    @PostMapping("/greet")
    public Map<String, String> greet(@RequestBody Map<String, String> request) {
        String name = request.getOrDefault("name", "Guest");
        Map<String, String> response = new HashMap<>();
        response.put("greeting", "Namaste " + name + "!");
        response.put("timestamp", String.valueOf(System.currentTimeMillis()));
        return response;
    }
}
