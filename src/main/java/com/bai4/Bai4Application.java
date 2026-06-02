package com.bai4;

import com.bai4.entity.User;
import com.bai4.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Bai4Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai4Application.class, args);
    }

    @Bean
    CommandLineRunner init(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (userRepository.findByUsername("admin").isEmpty()) {

                User user = new User();

                user.setUsername("admin");
                user.setPassword(
                        passwordEncoder.encode("123456")
                );

                user.setRole("ADMIN");
                user.setEnabled(true);

                userRepository.save(user);

                System.out.println("Đã tạo user admin");
            }
        };
    }
}