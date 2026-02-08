package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ExampleSpringApplication {

	public static void main(String[] args) {
		var ctx = SpringApplication.run(ExampleSpringApplication.class, args);

		MyFirstService firstService = ctx.getBean(MyFirstService.class);
		System.out.println(firstService.tellAStory());
//
//		//Environment Beans
//		System.out.println(firstService.getJavaVersion());
//		System.out.println(firstService.getOSName());

//		Applciation.properties file Read
//		System.out.println(firstService.readProp());

		//Custom.properties read
		System.out.println(firstService.getCustomPropertyFromAnotherFile()); //Custom.properties
		System.out.println(firstService.getCustomPropertyFromAnotherFile2()); //custom.properties.2
		System.out.println(firstService.getCustomProperty());			//application.properties

	}

}
