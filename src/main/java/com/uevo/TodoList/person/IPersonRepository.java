package com.uevo.TodoList.person;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IPersonRepository extends JpaRepository<PersonModel, UUID>{
    PersonModel findByName(String name);
}
