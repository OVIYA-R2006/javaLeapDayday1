package com.example.studentcrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yaml.snakeyaml.events.Event.ID;

import com.example.studentcrud.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Long> {
	
}
