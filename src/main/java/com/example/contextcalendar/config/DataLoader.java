
package com.example.contextcalendar.config;

import com.example.contextcalendar.model.Content;
import com.example.contextcalendar.repository.ContentRepository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ContentRepository repository;
    private final ObjectMapper objectMapper;

    public DataLoader(ContentRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }


    @Override
    public void run(String... args) throws Exception {
        try (InputStream inputStream =
                     TypeReference.class.getResourceAsStream("/data/content.json")) {

            if (inputStream == null) {
                System.out.println("JSON FILE NOT FOUND!");
                return;
            }

            List<Content> contents = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Content>>() {}
            );

            System.out.println("JSON RECORDS LOADED: " + contents.size());

            repository.saveAll(contents);

            System.out.println("DATABASE RECORDS: " + repository.count());
        }
    }

}


