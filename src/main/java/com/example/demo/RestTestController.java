// springboot template
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestTestController {

    @GetMapping("/test")
    public String testEndpoint() {
        return "Hello, this is a test endpoint!";
    }

    @GetMapping("/message")
    public Message message() {
        return new Message("This is a message");
    }
}