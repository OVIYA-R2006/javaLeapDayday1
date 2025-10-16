package com.example.studentcrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.repository.StudentRepository;
import com.example.studentcrud.entity.Student;

@RestController
@RequestMapping("/students")
public class StudentController {
	private static final String  = null;
	@Autowired
	private StudentRepository studentRepository;
	
	@PostMapping
	public Student CreateStudent(@RequestBody Student student )
	{
		return StudentRepository.save(student);
	}
	@GetMapping
	public List<Student> getAllStudents()
	{
		return studentRepository.findAll();
	}
	@GetMapping("/{id}")
	public Student getStudentBuId(@PathVariable Long id)
	{
		return studentRepository.findAll().orElse(null);
	}
	
	@PutMapping("/{id}")
	public Student updateStudents(@PathVariable Long id ,
	@RequestBody Student updateStudent)
	{
		Student student=studentRepository.findAll().orElse(null);
		if(student=null)
		{
			student.setName(updateStudent.getName());
			student.setEmail(updateStudent.getEmail());
			return studentRepository.save(student);
		}
		return null;
	}
	@DeleteMapping("/{id}"){
		public String deletestudent(@PathVariable Long id )
		{
			studentRepository.deleteById(id);
			return "Student deleted successfully !";
		}
	}
}