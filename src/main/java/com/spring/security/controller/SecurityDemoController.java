package com.spring.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Demo controller to verify Spring Security authentication & role-based access.
 *
 * <p>
 * Endpoints:
 * <ul>
 * <li>/api/public - requires authentication (any user)</li>
 * <li>/api/user - requires USER or ADMIN role</li>
 * <li>/api/admin - requires ADMIN role only</li>
 * </ul>
 * </p>
 */
@RestController
@RequestMapping("/api")
public class SecurityDemoController {

	/**
	 * Requires authentication (any logged-in user).
	 */
	@GetMapping("/public")
	public String publicApi() {
		return "Public API - Authentication required";
	}

	/**
	 * Requires USER or ADMIN role.
	 */
	@GetMapping("/user")
	public String userApi() {
		return "User API - Authenticated USER or ADMIN";
	}

	/**
	 * Requires ADMIN role.
	 */
	@GetMapping("/admin")
	public String adminApi() {
		return "Admin API - Authenticated ADMIN only";
	}
}
