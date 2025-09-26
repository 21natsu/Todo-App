package com.example.todoapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.todoapp.entity.TodoEntity;
import com.example.todoapp.repository.TodoRepository;

import lombok.RequiredArgsConstructor;


//here Controller class accept https request from browser
@Controller
@RequiredArgsConstructor
public class TodoController {
	
	private final TodoRepository todoRepository;

	@GetMapping({"","/","/home"})
	public String getMethodName(Model model) {
		model.addAttribute("todos", todoRepository.findAll());
		return "index";
	}
	
	@PostMapping("/add")
	public String add(@RequestParam String title) {
		TodoEntity newTodo= TodoEntity.builder()
				.title(title)
				.completed(false)
				.build();
		todoRepository.save(newTodo);
		return "redirect:/";
	}
	
	@GetMapping("/update/{id}")
	public String update(@PathVariable Long id) {
	 TodoEntity exsistingTodo=	todoRepository.findById(id)
		    .orElseThrow(()-> new RuntimeException("Todo is not found:"+id));
	  exsistingTodo.setCompleted(true);
	  todoRepository.save(exsistingTodo);
	  return "redirect:/";
	}
	
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
	 TodoEntity exsistingTodo=	todoRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("Todo is not found:"+id));
		todoRepository.delete(exsistingTodo);
		return "redirect:/";
	}
	// Toggles the 'completed' status
	@GetMapping("/toggle/{id}")
	public String toggleCompletion(@PathVariable Long id) {
	    TodoEntity existingTodo = todoRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Todo is not found:" + id));
	    
	    // Toggles the current state (true becomes false, false becomes true)
	    existingTodo.setCompleted(!existingTodo.isCompleted());
	    
	    todoRepository.save(existingTodo);
	    return "redirect:/";
	}
}
