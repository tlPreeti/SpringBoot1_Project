package com.example.SpringBoot1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SpringBoot1.Entity.Student_Entity;

public interface Student_Repository  extends JpaRepository<Student_Entity, Integer>{

}
