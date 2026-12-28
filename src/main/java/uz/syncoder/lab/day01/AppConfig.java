package uz.syncoder.lab.day01;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Parrot parrot() {
        return new Parrot();
    }
}
