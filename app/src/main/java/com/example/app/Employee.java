package com.example.app;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({ "dev", "test" })
public class Employee {
    public Employee() {
        System.out.println("employee is created");
    }
}
