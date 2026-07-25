package com.dhuds.dailymon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class DailymonPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(DailymonPlatformApplication.class, args);
    }

}
