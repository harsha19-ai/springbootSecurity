package com.security.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // .securityMatcher("/api/**") // Scopes the chain to specific paths
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public").permitAll()
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults())
            .formLogin(Customizer.withDefaults());
            

        return http.build();
    }
    @Bean
    public UserDetailsService userDetailService(){
        UserDetails user1=User.withUsername("user").password("{noop}1111").roles("USER").build();
        UserDetails admin=User.withUsername("admin").password("{noop}2222").roles("ADMIN").build();
        // JdbcUserDetailsManager userDetailsManager=new JdbcUserDetailsManager(datasource);
        return new InMemoryUserDetailsManager(user1,admin);

    }

}
