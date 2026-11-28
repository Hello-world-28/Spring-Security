package com.example.SBIBank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("Controller")//outside main dir
public class SbiBankApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbiBankApplication.class, args);
	}

}
