CREATE TABLE IF NOT EXISTS content (
                          id SERIAL PRIMARY KEY,
                          title VARCHAR(255) NOT NULL,
                          description VARCHAR(1000),
                          status VARCHAR(50),
                          content_type VARCHAR(50),
                          date_created TIMESTAMP,
                          date_updated TIMESTAMP,
                          url VARCHAR(500)
    );


-- INSERT INTO content (
--     title,
--     description,
--     status,
--     content_type,
--     date_created
-- )
-- VALUES (
--            'Learning Spring Boot',
--            'Understanding Spring JDBC and H2',
--            'IN_PROGRESS',
--            'COURSE',
--            CURRENT_TIMESTAMP
--        );