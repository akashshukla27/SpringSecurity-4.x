package com.spring.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security configuration for Spring Boot 4.0.1.
 *
 * <p>
 * Uses Spring Security 7.0.2 with a component-based configuration approach and
 * in-memory authentication.
 * </p>
 *
 * <p>
 * Compatible with Java 17+ and secure-by-default principles.
 * </p>
 *
 * <p>
 * Note: In-memory authentication is intended for demos and non-production use
 * cases.
 * </p>
 */
@Configuration
public class SecurityConfig {

	/**
	 * Configures HTTP security and authorization rules.
	 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http
				// Disable CSRF for stateless APIs and Swagger access
				.csrf(csrf -> csrf.disable())

				// Authorization rules
				.authorizeHttpRequests(auth -> auth
						// Swagger / OpenAPI endpoints
						.requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

						// Role-based access
						.requestMatchers("/api/admin/**").hasRole("ADMIN").requestMatchers("/api/user/**")
						.hasAnyRole("USER", "ADMIN")

						// All other requests
						.anyRequest().authenticated())

				// HTTP Basic authentication
				.httpBasic(Customizer.withDefaults());

		return http.build();
	}

	/**
	 * Defines in-memory users with roles.
	 */
	@Bean
	UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {

		UserDetails user = User.builder().username("akash.user").password(passwordEncoder.encode("akash.user"))
				.roles("USER").build();

		UserDetails admin = User.builder().username("akash.admin").password(passwordEncoder.encode("akash.admin"))
				.roles("ADMIN").build();

		return new InMemoryUserDetailsManager(user, admin);
	}

	/**
	 * Provides BCrypt password encoding.
	 */
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
