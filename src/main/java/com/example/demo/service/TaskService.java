package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Dtos.TaskRequest;
import com.example.demo.Dtos.TaskResponse;
import com.example.demo.entity.TaskEntity;
import com.example.demo.repository.TaskRepository;

@Service
public class TaskService {
	
	private final TaskRepository repository;
	
	public TaskService(TaskRepository repository) {
		this.repository= repository;
		
	}
	
	public List<TaskResponse> findAll(){
		return repository.findAll()
				.stream()
				.map(t -> new TaskResponse(t.getId(),
										  t.getTitle(),  
										  t.getDescription(), 
										   t.getCompleted())).toList();
	}
	
	public TaskResponse create(TaskRequest request) {
		TaskEntity taskEntity = new TaskEntity();
		taskEntity.setTitle(request.title());
		taskEntity.setDescription(request.description());
		taskEntity.setCompleted(false);
		TaskEntity saved =repository.save(taskEntity);
		return new TaskResponse(saved.getId(), saved.getTitle(), saved.getDescription(), saved.getCompleted());
		
	}
	
	public TaskResponse update(Long id, TaskRequest request) {
		TaskEntity task = repository.findById(id).orElseThrow(()-> new RuntimeException("Task not found"));
		task.setTitle(request.title());
		task.setDescription(request.description());
		TaskEntity saved = repository.save(task);
		return new TaskResponse(saved.getId(),saved.getTitle(), saved.getDescription(), saved.getCompleted() );
		
	}
	
	public void delete(Long id) {
		repository.deleteById(id);
	}
	
	public TaskResponse tareaCompletada(Long id) {
		TaskEntity task = repository.findById(id).orElseThrow();
		task.setCompleted(!task.getCompleted());
		TaskEntity saved = repository.save(task);
		return new TaskResponse(saved.getId(),saved.getTitle(), saved.getDescription(), saved.getCompleted() );
		
	}

}
