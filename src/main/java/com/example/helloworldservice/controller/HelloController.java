package com.example.helloworldservice.controller;

import com.example.helloworldservice.model.GreetingResponse;
import com.example.helloworldservice.service.HelloService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final HelloService helloService;

    public HelloController(HelloService helloService){
        this.helloService = helloService;
    }

    @GetMapping("/hi")
    public GreetingResponse sayHello(){
        return helloService.sayHello("World");
    }

    @GetMapping("/hi/{name}")
    public GreetingResponse sayHelloToName(@PathVariable("name") String name){
        return helloService.sayHello(name);
    }
}
