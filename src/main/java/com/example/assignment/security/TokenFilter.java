package com.example.assignment.security;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class TokenFilter extends OncePerRequestFilter{
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) 
			throws ServletException, IOException {
		
		String token = request.getHeader("X-AUTH-TOKEN");
		
		if(token == null || !token.contains(":")) {
			response.setStatus(401);
			response.setContentType("application/json");
			response.getWriter().write("{\"error\":\"UNAUTHORIZED\",\"message\":\"Missing or invalid token\"}");
			return;
		}
		
		String[] parts = token.split(":");
		String userId = parts[0];
		String role = parts[1];
		
		request.setAttribute("userId", userId);
		request.setAttribute("role", role);
		
		filterChain.doFilter(request, response);
	}

}
