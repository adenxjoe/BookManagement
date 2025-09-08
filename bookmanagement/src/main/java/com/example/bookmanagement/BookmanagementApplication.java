package com.example.bookmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BookmanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookmanagementApplication.class, args);

//		String plain = (args != null && args.length > 0) ? args[0] : "userpass";
//		PasswordEncoder encoder = new BCryptPasswordEncoder();
//		String hash = encoder.encode(plain);
//		System.out.println("Plain : " + plain);
//		System.out.println("BCrypt: " + hash);

	}
}
