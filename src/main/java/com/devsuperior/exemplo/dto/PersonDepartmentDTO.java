package com.devsuperior.exemplo.dto;

import com.devsuperior.exemplo.entities.Person;

public class PersonDepartmentDTO {   //Classe para representar os dados da requisicao pessoa aninhada com departamento

	private Long id;
	private String name;
	private Double salary;
	private DepartmentDTO department;
	
	public PersonDepartmentDTO() {
		
	}
	
	public PersonDepartmentDTO(Long id, String name, Double salary, DepartmentDTO department) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public PersonDepartmentDTO(Person entity) {
		
		id = entity.getId();
		name = entity.getName();
		salary = entity.getSalary();
		department = new DepartmentDTO(entity.getDepartment());
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Double getSalary() {
		return salary;
	}


	public void setSalary(Double salary) {
		this.salary = salary;
	}


	public DepartmentDTO getDepartment() {
		return department;
	}


	public void setDepartment(DepartmentDTO department) {
		this.department = department;
	}
	
	
}
