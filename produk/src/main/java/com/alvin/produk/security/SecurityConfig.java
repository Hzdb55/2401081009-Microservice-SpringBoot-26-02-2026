package com.alvin.produk.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
public class SecurityConfig {


    private final JwtAuthenticationFilter jwtAuthenticationFilter;


    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }



    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {


        http

        .csrf(csrf -> csrf.disable())


        .sessionManagement(session ->
                session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS
                )
        )


        .authorizeHttpRequests(auth -> auth


                // H2
                .requestMatchers(
                        "/h2-console/**"
                )
                .permitAll()


                // ACTUATOR
                .requestMatchers(
                        "/actuator/**"
                )
                .permitAll()


                // TESTING MONITORING
                // GET PRODUK PUBLIC
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/produk/**"
                )
                .permitAll()


                // POST tetap ADMIN
                .requestMatchers(
                        HttpMethod.POST,
                        "/api/produk/**"
                )
                .permitAll()


                // DELETE tetap ADMIN
                .requestMatchers(
                        HttpMethod.DELETE,
                        "/api/produk/**"
                )
                .permitAll()


                .anyRequest()
                .authenticated()

        )



        .headers(headers ->
                headers.frameOptions(
                        frame -> frame.disable()
                )
        )



        .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
        );


        return http.build();
    }
}