package com.code.FirstRestApi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLOutput;

@RestController
public class WelcomeControlller {
//
//    @GetMapping("/welcome")
//    public String getWelcomeMsg() {
//        String msg = "Welcome To Ashok IT..!!";
//        return msg;
//    }
    @Autowired
    private Environment env;

    @GetMapping("/welcome")
    public String getWelcomeMsg() {
        String port = env.getProperty("server.port");

        String msg = "Welcome To Ashok.!! (" + port + ")";
        return msg;
    }

}
