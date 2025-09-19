package com.singleton_vs_prototype;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SingletonVsPrototypeApplication implements CommandLineRunner {

	private final BeanService beanService;

  public SingletonVsPrototypeApplication(BeanService beanService) {
    this.beanService = beanService;
  }

  public static void main(String[] args) {
		SpringApplication.run(SingletonVsPrototypeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		beanService.printBeans();
	}
}
