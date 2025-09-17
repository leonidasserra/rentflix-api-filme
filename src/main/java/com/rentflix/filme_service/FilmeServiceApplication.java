package com.rentflix.filme_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class FilmeServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FilmeServiceApplication.class, args);
	}

}
