package com.sunita.restapi;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
public class helloWorldController {
    
    @RequestMapping("/hello")
    public String helloWorld() {
        return "Hello World!";
    }
    
}
