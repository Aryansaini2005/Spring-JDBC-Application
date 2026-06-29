package com.saini.SpringJDBCdemo;

import com.saini.SpringJDBCdemo.model.Alien;
import com.saini.SpringJDBCdemo.repo.AlienRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJdbCdemoApplication {

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(SpringJdbCdemoApplication.class, args);

		Alien a1 = context.getBean(Alien.class);
		a1.setId(101);
		a1.setName("Aryan");
		a1.setTech("Java");

		AlienRepo repo = context.getBean(AlienRepo.class);
		repo.save(a1);
		System.out.println(repo.findAll());
	}

}
