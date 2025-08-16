package com.example.QuotesBackEnd;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Greet {

    @RequestMapping("/greet")
    public String greet(){
        return "this is working fine";
    }


}
