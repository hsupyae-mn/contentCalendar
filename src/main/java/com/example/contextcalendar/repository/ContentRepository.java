package com.example.contextcalendar.repository;

import com.example.contextcalendar.model.Content;
import com.example.contextcalendar.model.Status;
import org.springframework.boot.data.autoconfigure.metrics.DataMetricsProperties;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ContentRepository extends ListCrudRepository<Content,Integer> {

    List<Content> findAllByTitleContains(String keyboard);

    @Query("""
            select* from Content
                        where status= :status
            """)

    List<Content>listByStatus(@Param("status") Status status);


}
