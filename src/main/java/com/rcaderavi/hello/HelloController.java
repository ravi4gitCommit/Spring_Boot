package com.rcaderavi.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    public String hello(){
        return "Hello world we call";
    }

    @GetMapping("hello1")
    public String hello1(){
        return "Hello world show on local host";
    }
}
