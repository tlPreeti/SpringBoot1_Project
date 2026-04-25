package com.example.SpringBoot1.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringBoot1.Entity.Student_Entity;
import com.example.SpringBoot1.Repository.Student_Repository;

@RestController
@RequestMapping("/students")
public class Student_Controller {
	@Autowired
	private Student_Repository studentRepository;
	
	@PostMapping("/save")
	public Student_Entity save(@RequestBody Student_Entity  stu) {
		return studentRepository.save(stu);
	}
	
	@GetMapping ("/getAll")
	public List<Student_Entity> getAll(){
		return studentRepository.findAll();
	}
	
	@GetMapping("/get/{id}")
	public Student_Entity getId(@PathVariable int id) {
		return studentRepository.findById(id).orElse(null);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteById(@PathVariable int id) {
		studentRepository.deleteById(id);
		return "Student delete Successfully with id:"+id;
	}
	
	

}
