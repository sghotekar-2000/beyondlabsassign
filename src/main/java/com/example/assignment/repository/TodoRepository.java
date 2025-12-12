package com.example.assignment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.assignment.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long>{
	List<Todo> findByuserId(String userId);

}
