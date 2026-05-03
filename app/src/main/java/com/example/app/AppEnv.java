package com.example.app;

import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AppEnv {

    @Autowired
    private Environment env;

    public void print() {
        String name = env.getProperty("app.name");
        System.out.println(name);
    }
}
