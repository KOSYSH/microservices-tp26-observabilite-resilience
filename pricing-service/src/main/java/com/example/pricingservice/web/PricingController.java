package com.example.pricingservice.web;

import java.util.concurrent.ThreadLocalRandom;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/prices")
public class PricingController {
    @GetMapping("/{bookId}")
    public double price(@PathVariable long bookId, @RequestParam(defaultValue = "false") boolean fail) {
        if (fail) {
            throw new IllegalStateException("Pricing down (forced)");
        }
        if (ThreadLocalRandom.current().nextInt(100) < 30) {
            throw new IllegalStateException("Random failure");
        }
        return 50.0 + (bookId % 10) * 5.0;
    }
}
