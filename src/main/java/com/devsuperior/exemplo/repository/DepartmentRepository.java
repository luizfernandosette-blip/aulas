package com.devsuperior.exemplo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsuperior.exemplo.entities.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
