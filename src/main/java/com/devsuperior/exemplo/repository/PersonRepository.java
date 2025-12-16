package com.devsuperior.exemplo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsuperior.exemplo.entities.Person;

public interface PersonRepository extends JpaRepository<Person, Long>{

}
