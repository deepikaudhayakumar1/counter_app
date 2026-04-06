package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.w3c.dom.css.Counter;

import com.example.demo.entity.counterEntity;

public interface counterRepo extends JpaRepository<counterEntity, Long>{

    
} 