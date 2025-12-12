package com.example.assignment.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.assignment.entity.Todo;
import com.example.assignment.repository.TodoRepository;
import com.example.assignment.security.ForbiddenException;

@Service
public class TodoService {
	
	@Autowired
	private TodoRepository repo;
	
	public Todo create(Todo todo) {
	    if (todo.getStatus() == null || todo.getStatus().isEmpty()) {
	        todo.setStatus("PENDING");
	    }
	    return repo.save(todo);
	}
	
	public List<Todo> listByUser(String userId){
		return repo.findByuserId(userId);
	}
	
	public Todo updateStatus(Long id, String status, String tokenUser, String role) {
		Todo todo = repo.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found."));
		
		if(role.equals("USER") && !todo.getUserId().equals(tokenUser)) {
			throw new ForbiddenException("User may update only their own todos.");
		}
		
		todo.setStatus(status);
		return repo.save(todo);
	}

}
