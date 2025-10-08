package com.rrdm.employeemanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class EmployeemanagerApplication {


	public static void main(String[] args) {
		SpringApplication.run(EmployeemanagerApplication.class, args);
	}

}


//docker run --name postgres-db -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=mypassword  -e POSTGRES_DB=empman  -p 5432:5432  -d postgres