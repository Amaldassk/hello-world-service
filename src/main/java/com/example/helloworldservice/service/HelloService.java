package com.example.helloworldservice.service;

import com.example.helloworldservice.model.GreetingResponse;
import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public GreetingResponse sayHello(String name){
        String message = "Hello " + name + "! Welcome";
        return new GreetingResponse(message);
    }
}
