package com.rcaderavi.hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloApplication.class, args);
		System.out.println("helo test app");
		//spring managr obj = bean

		HelloController controller = new HelloController();
		String s = controller.hello();
		System.out.println(s);

	}
}
