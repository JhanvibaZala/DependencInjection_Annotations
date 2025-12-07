package com.jhanviba.myApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class Desktop implements Computer {
    public void compile(){
        System.out.println("complied with 404 bugs but faster");
    }
}
