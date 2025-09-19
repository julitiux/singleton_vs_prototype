package com.singleton_vs_prototype;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SingletonVsPrototypeApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SingletonVsPrototypeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

	}
}
