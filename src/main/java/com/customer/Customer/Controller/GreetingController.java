package com.customer.Customer.Controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/greet")
public class GreetingController {

    private static  Map<String, String> GREETINGS = Map.of(
            "english", "Hello",
            "hindi", "नमस्ते"
    );

    @GetMapping("/{name}")
    public String greetUser(@PathVariable String name,
            @RequestParam(defaultValue = "english") String lang) {

        String greeting = GREETINGS.getOrDefault(lang.toLowerCase(), "Hello");
        return greeting + " " + name;
    }
}
