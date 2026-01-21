package com.bezkoder.spring.jpa.h2.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {
    @PostMapping("/save")
    public String save(){
        return "Hello World";
    }
}
