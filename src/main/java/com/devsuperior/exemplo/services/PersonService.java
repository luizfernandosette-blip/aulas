package com.devsuperior.exemplo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsuperior.exemplo.dto.PersonDTO;
import com.devsuperior.exemplo.dto.PersonDepartmentDTO;
import com.devsuperior.exemplo.entities.Department;
import com.devsuperior.exemplo.entities.Person;
import com.devsuperior.exemplo.repository.DepartmentRepository;
import com.devsuperior.exemplo.repository.PersonRepository;

@Service
public class PersonService {
	
	@Autowired
	PersonRepository repository;
	
	@Autowired
	DepartmentRepository departmentRepo;
	
	public PersonDepartmentDTO insert(PersonDepartmentDTO dto) {
		
		Person entity = new Person();
		entity.setName(dto.getName());
		entity.setSalary(dto.getSalary());
		
		Department dept = departmentRepo.getReferenceById(dto.getDepartment().getId());
		//Department dept = new Department();
		//dept.setId(dto.getDepartment().getId());
		
		entity.setDepartment(dept); //apontamento do departamento ao person
		
		entity = repository.save(entity);
		return new PersonDepartmentDTO(entity);
	}
	
	public PersonDTO insert(PersonDTO dto) {
		
		Person entity = new Person();
		entity.setName(dto.getName());
		entity.setSalary(dto.getSalary());
		
		Department dept = departmentRepo.getReferenceById(dto.getDepartmentId());
		//Department dept = new Department();
		//dept.setId(dto.getDepartment().getId());
		
		entity.setDepartment(dept); //apontamento do departamento ao person
		
		entity = repository.save(entity);
		return new PersonDTO(entity);
	}

}
