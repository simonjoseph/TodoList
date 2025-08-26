package com.uevo.TodoList.person;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private IPersonRepository personRepository;
    
    @PostMapping("/")
    public ResponseEntity createPerson(@RequestBody PersonModel personModel){

        var existsPerson = this.personRepository.findByName(personModel.getName());

        if (existsPerson != null){
            System.out.println("Person already exists");
            return ResponseEntity.status(400).body(null);
        }

        var person = this.personRepository.save(personModel);
        return ResponseEntity.status(201).body(person);
    }

}
