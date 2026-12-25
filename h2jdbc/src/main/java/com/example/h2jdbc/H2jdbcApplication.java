package com.example.h2jdbc;

import com.example.h2jdbc.model.Alien;
import com.example.h2jdbc.repo.AlienRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class H2jdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(H2jdbcApplication.class, args);

        Alien a = context.getBean(Alien.class);
        a.setId(104);
        a.setName("Alien 1");
        a.setTech("Java");

        AlienRepo repo = context.getBean(AlienRepo.class);
        repo.save(a);
        List<Alien> aliens = repo.findAll();
        System.out.println(aliens);
	}

}
