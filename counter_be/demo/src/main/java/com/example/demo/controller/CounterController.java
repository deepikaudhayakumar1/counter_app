package com.example.demo.controller;


import com.example.demo.service.counterService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class CounterController {

    @Autowired
    private counterService service;

    @GetMapping("/count")
    public int getCount() {
        return service.getCount();
    }

    @PostMapping("/increment")
    public int increment() {
        return service.increment();
    }

    @PostMapping("/decrement")
    public int decrement() {
        return service.decrement();
    }

    @PostMapping("/reset")
    public int reset() {
        return service.reset();
    }
}