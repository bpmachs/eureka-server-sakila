package com.sakila.eureka_server_sakila;

import com.netflix.discovery.shared.transport.jersey.TransportClientFactories;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerSakilaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerSakilaApplication.class, args);
    }


}
