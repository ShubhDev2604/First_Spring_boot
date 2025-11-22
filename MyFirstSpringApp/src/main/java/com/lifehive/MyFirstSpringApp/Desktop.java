package com.lifehive.MyFirstSpringApp;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer{
    public void bugg() {
        System.out.println("Debugging Bug 404 with Desktop");
    }
}
