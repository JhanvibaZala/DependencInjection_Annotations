package com.jhanviba.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//using component the spring will understand which class obj to create
@Component
public class Dev {
//     1. field injection
    @Autowired
    @Qualifier("desktop")
    private Computer comp;

//    2. Setter injection
//    @Autowired
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }

//    3. Constructor - w/o using @Autowired
//    public Dev(Laptop laptop) {
//        this.laptop = laptop;
//    }
    public void build() {
        comp.compile();
        System.out.println("working on an awesome project!");
    }
}
