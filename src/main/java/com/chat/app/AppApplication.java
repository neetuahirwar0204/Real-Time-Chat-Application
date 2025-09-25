package com.chat.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@Controller  // Add controller annotation here
public class AppApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppApplication.class, args);
    }

    // Home page mapping
    @GetMapping("/")
    public String chat() {
        return "chat";  // Make sure index.html exists in src/main/resources/templates/
    }
}
