package com.example.contextcalendar;

import com.example.contextcalendar.config.ContentCalendarProperties;
import com.example.contextcalendar.model.Content;
import com.example.contextcalendar.model.Status;
import com.example.contextcalendar.model.Type;
import com.example.contextcalendar.repository.ContentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@EnableConfigurationProperties(ContentCalendarProperties.class)
@SpringBootApplication
public class ContextcalendarApplication {

    public static void main(String[] args) {

        SpringApplication.run(ContextcalendarApplication.class, args);
    }


    }






