package com.example.bookservice.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InstanceController {
    private final int port;

    public InstanceController(@Value("${server.port}") int port) {
        this.port = port;
    }

    @GetMapping("/api/debug/instance")
    public String instance() {
        return "instance=" + System.getenv().getOrDefault("HOSTNAME", "local") + " internalPort=" + port;
    }
}
