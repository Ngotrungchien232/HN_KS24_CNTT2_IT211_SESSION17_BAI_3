package com.session17_bai3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity // bat phan quyen cap do method voi @PreAuthorize
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .httpBasic(basic -> {});
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Tao cac tai khoan nguoi dung gia lap de test
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();

        manager.createUser(User.withUsername("po1")
            .password(passwordEncoder.encode("123456"))
            .roles("PO")
            .build());

        manager.createUser(User.withUsername("sm1")
            .password(passwordEncoder.encode("123456"))
            .roles("SM")
            .build());

        manager.createUser(User.withUsername("dev1")
            .password(passwordEncoder.encode("123456"))
            .roles("DEV")
            .build());

        manager.createUser(User.withUsername("qa1")
            .password(passwordEncoder.encode("123456"))
            .roles("QA")
            .build());

        return manager;
    }
}
