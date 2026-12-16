package com.pluralsight.personboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PersonController {
    PersonRepository repository;

    @Autowired
    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/greeting")
    public String greet() {
        return "hello world.";
    }

    @GetMapping("/person")
    public List<Person> getPerson() {
        return this.repository.findAll();
    }
}
