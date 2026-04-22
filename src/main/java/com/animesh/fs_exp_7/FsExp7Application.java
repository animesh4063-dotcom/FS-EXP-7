package com.animesh.fs_exp_7;

import com.animesh.fs_exp_7.entity.AppUser;
import com.animesh.fs_exp_7.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FsExp7Application {

    public static void main(String[] args) {
        SpringApplication.run(FsExp7Application.class, args);
    }

    @Bean
    public CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            userRepository.deleteAll(); // Clear old data on restart

            System.out.println("=== SEEDING SECURITY USERS ===");

            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("password123")); // NEVER store plain text!
            admin.setRole("ADMIN");
            userRepository.save(admin);

            AppUser user = new AppUser();
            user.setUsername("student");
            user.setPassword(passwordEncoder.encode("password123"));
            user.setRole("USER");
            userRepository.save(user);

            System.out.println("Users Created: [admin] and [student]. Password for both is 'password123'");
        };
    }
}