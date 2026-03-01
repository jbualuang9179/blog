package com.jirapong.blog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @GetMapping("/api/v1/greeting")
    public String greeting() {
        return "greeting";
    }

}
