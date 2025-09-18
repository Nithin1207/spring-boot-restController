package com.putti.myclass;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.putti.myclass.repo.JobPostRepo;

@SpringBootApplication
public class MyclassApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(MyclassApplication.class, args);
		JobPostRepo repo = context.getBean(JobPostRepo.class);

	}

}
