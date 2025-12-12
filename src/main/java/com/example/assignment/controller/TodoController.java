package com.example.assignment.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.assignment.entity.Todo;
import com.example.assignment.security.ForbiddenException;
import com.example.assignment.service.TodoService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.ValidationException;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
	
	@Autowired
	private TodoService todoService;
	
	private String getUser(HttpServletRequest req) {
		return (String) req.getAttribute("userId");
	}
	
	private String getRole(HttpServletRequest req) {
		return (String) req.getAttribute("role");
	}
	
	//1. Create Todo
	@PostMapping
	public Todo create(@RequestBody @Valid Todo todo, HttpServletRequest req) {
		String tokenUser = getUser(req);
		String role = getRole(req);
		
		if(role.equals("USER") && !todo.getUserId().equals(tokenUser)) {
			throw new ForbiddenException("User can create only their own todos.");
			}
		return todoService.create(todo);		
	}
	
	//2. List My Todos
	@GetMapping("/me")
	public List<Todo> listMyTodos(HttpServletRequest req){
		return todoService.listByUser(getUser(req));
	}
	
	//3. List todos for a user (Admin)
	@GetMapping("/user/{userId}")
	public List<Todo> listByUser(@PathVariable String userId, HttpServletRequest req){
		if(!getRole(req).equals("ADMIN")) {
			throw new ForbiddenException("Admins only.");
		}
		return todoService.listByUser(userId);
		
	}
	
	//4. Update Status
	@PatchMapping("/{id}/status")
	public Todo updateStatus(@PathVariable Long id,
			@RequestBody Map<String, String> body, HttpServletRequest req) {
		
		String status = body.get("status");
		if(!status.equals("PENDING") && !status.equals("DONE"))
			throw new ValidationException("Invalid status");
		
		return todoService.updateStatus(id, status, getUser(req), getRole(req));
	}
		

}

