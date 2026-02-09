package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dtos.TaskRequest;
import com.example.demo.Dtos.TaskResponse;
import com.example.demo.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {
	private final TaskService service;
	public TaskController(TaskService service) {
		this.service= service;
	}
	
	@GetMapping
	public List<TaskResponse> getAll(){
		return service.findAll();
	}
	
	@PostMapping
	public TaskResponse create(@Valid @RequestBody TaskRequest request) {
		return service.create(request);
	}
	
	@PutMapping("/{id}")
	public TaskResponse update(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
		return service.update(id, request);
	}
	
	@PatchMapping("/{id}/toogle")
	public TaskResponse toogle(@PathVariable Long id) {
		return service.tareaCompletada(id);
	}
	
	//Voy a dejar un comentario 
	@DeleteMapping("/{id}")
	public void delete (@PathVariable Long id) {
		service.delete(id);
	}
}
