package com.jhanviba.myApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyAppApplication {

	public static void main(String[] args) {

        // create object of the "Dev" class
//        Dev obj = new Dev();
//        obj.build();

//        but we want spring to create one, so use context
		ApplicationContext context =  SpringApplication.run(MyAppApplication.class, args);
        Dev obj = context.getBean(Dev.class);
        obj.build();
	}

}
