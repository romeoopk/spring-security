package com.springsecurity.secure.config;

import com.springsecurity.secure.filter.JWTFilter;
import com.springsecurity.secure.service.MyUserDetailsService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {

        private MyUserDetailsService myUserDetailsService;

        @Autowired
        JWTFilter jwtFilter;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            return http.csrf(AbstractHttpConfigurer::disable)
                    .authenticationProvider(authenticationProvider())
                    .authorizeHttpRequests(request -> request.requestMatchers("register", "login").permitAll())
                    .authorizeHttpRequests(request -> request.anyRequest().authenticated())
                    .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                    .build();
        }

//        @Bean
//        public UserDetailsService userDetailsService() {
//
//
//            UserDetails user1 = User.withDefaultPasswordEncoder().username("hsk").password("test").roles("USER").build();
//            UserDetails user2 = User.withDefaultPasswordEncoder().username("tahir").password("test").roles("ADMIN").build();
//
//                    return new InMemoryUserDetailsManager(user1, user2);
//                }

        @Bean
        public AuthenticationProvider authenticationProvider() {
            DaoAuthenticationProvider provider = new DaoAuthenticationProvider(myUserDetailsService);
            provider.setPasswordEncoder(new BCryptPasswordEncoder());
            return provider;
        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
            return configuration.getAuthenticationManager();
        }

}
