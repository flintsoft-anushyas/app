package com.example.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AppValue {
    @Value("${app.name}")
    private String name;

    @Value("${app.author}")
    private String author;

    public void print() {
        System.out.println(name + "-" + author);
    }
}
