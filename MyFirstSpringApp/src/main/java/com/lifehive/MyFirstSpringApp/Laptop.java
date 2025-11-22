package com.lifehive.MyFirstSpringApp;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("Desktop")
public class Laptop implements Computer{
    public void bugg() {
        System.out.println("Debugging Bug 404");
    }
}
