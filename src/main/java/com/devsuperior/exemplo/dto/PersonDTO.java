package com.devsuperior.exemplo.dto;

import com.devsuperior.exemplo.entities.Person;

public class PersonDTO { //DTO person sem classe aninhada para representar o segundo tipo de requisicao POST

	private Long id;
	private String name;
	private Double salary;
	private Long departmentId;
	
	public PersonDTO() {
		
	}
	
	public PersonDTO(Person entity) {
		id = entity.getId();
		name = entity.getName();
		salary = entity.getSalary();
		departmentId = entity.getDepartment().getId();
	}

	public PersonDTO(Long id, String name, Double salary, Long departmentId) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.departmentId = departmentId;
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

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}
	
	
	
	
}
