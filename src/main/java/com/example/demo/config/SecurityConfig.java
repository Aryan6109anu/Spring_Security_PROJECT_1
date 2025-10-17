package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)// comulsary for custom login like admin/user
public class SecurityConfig  {
	
	@Bean
	public UserDetailsService userDetailsService() {
		
		UserDetails user =  User.withUsername("user")
				.password(passwordEncoder().encode("1234"))
				.roles("USER")
				.build();
		UserDetails admin =  User.withUsername("admin")
				.password(passwordEncoder().encode("5678"))
				.roles("ADMIN")
				.build();
	
		return new InMemoryUserDetailsManager(user,admin);
	}
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
        		// 👇 Public pages (no login required)
                .requestMatchers("/", "/home", "/about", "/contact", "/css/**", "/images/**").permitAll()
                // 👇 Admin/User protected pages
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")
                // 👇 Everything else requires login
                .anyRequest().authenticated()
                
        )
        .formLogin(form -> form
                .loginPage("/login")              // custom login page
                .defaultSuccessUrl("/welcome", true)
                .failureUrl("/login?error=true")  // 👈 yahi invalid login ke liye
                .permitAll()
        )
        .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        );

          return http.build();
}
}