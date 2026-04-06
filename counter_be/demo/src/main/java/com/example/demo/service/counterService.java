package com.example.demo.service;

import com.example.demo.entity.counterEntity;
import com.example.demo.repository.counterRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class counterService {

    @Autowired
    private counterRepo repository;

    // Get or create counter
    private counterEntity getCounter() {
        return repository.findAll().stream().findFirst().orElseGet(() -> {
            counterEntity c = new counterEntity();
            c.setValue(0);
            return repository.save(c);
        });
    }

    public int getCount() {
        return getCounter().getValue();
    }

    public int increment() {
        counterEntity c = getCounter();
        c.setValue(c.getValue() + 1);
        repository.save(c);
        return c.getValue();
    }

    public int decrement() {
        counterEntity c = getCounter();
        c.setValue(c.getValue() - 1);
        repository.save(c);
        return c.getValue();
    }

    public int reset() {
        counterEntity c = getCounter();
        c.setValue(0);
        repository.save(c);
        return c.getValue();
    }
}