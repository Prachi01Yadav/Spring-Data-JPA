package com.telusko.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @RequestMapping("/login")

    public String login(){
        return "LOGIN PAGE.....";
    }
}

//now we have two controllers, but spring is working fine,
// is because, on controller side we have something called
// front controller-which maps every request we used in request
// mapping, and manages when to call which controller.