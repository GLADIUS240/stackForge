package com.gladius.stackforge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class StackForgeApplication {

    public static void main(String[] args) {
        SpringApplication.run(StackForgeApplication.class, args);
    }

    @GetMapping("api/health-check")
    public String helthCheck() {
        return "ok";
    }

}
