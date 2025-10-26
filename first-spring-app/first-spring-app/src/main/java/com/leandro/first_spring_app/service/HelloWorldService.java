package com.leandro.first_spring_app.service;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String HelloWorldService(String name) {
        return "Hello world " + name;
    }
}
