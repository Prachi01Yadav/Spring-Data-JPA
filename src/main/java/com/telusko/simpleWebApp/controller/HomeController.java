package com.telusko.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //to call on server like /about /home or /anything
//@Controller
public class HomeController {

    @RequestMapping("/")
    //@ResponseBody it says I do not want the file I want the response body, because if we do not use RestController and this, then spring will search for a file,
    public String greet(){
        return "HEYYYY I am PRACHI :)";
    }

    @RequestMapping("/about")
    public String retAbout(){
        return "I do love CP so im experttt :)))  hihi joxx!!!";
    }
}
//Controller is not for any business logic, it just for accepting and  sending responses