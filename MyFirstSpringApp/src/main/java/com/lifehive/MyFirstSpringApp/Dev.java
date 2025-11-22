package com.lifehive.MyFirstSpringApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {
    @Autowired //field injection
    private Computer lap;

    //Constructor injection -> Default
//    public Dev(Laptop lap){
//        this.lap = lap;
//    }

    //Setter injection
//    @Autowired
//    public void setLaptop(Laptop lap) {
//        this.lap = lap;
//    }
    public void build() {
        System.out.println("I am a working dev");
        lap.bugg();
    }
}
