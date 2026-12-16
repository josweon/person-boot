package com.pluralsight.personboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class PersonController {
    PersonRepository repository;
    PersonService service;

    @Autowired
    public PersonController(PersonRepository repository, PersonService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping("/greeting")
    public String greet() {
        return "hello world.";
    }

    @GetMapping("/api/persons")
    public List<Person> getPerson() {
        return this.repository.findAll();
    }

    @GetMapping("/api/persons/{id}")
    public Person getPersonById(@PathVariable Long id) {
        Optional<Person> optionalPerson = this.repository.findById(id);

        return optionalPerson.orElse(null);
    }

    @PostMapping("/api/persons")
    public Person addPerson(@RequestBody Person person) {
        return this.repository.save(person);
    }
    @DeleteMapping("/api/persons/{id}")
    public ResponseEntity<Void> deletePersonById(@PathVariable Long id) {
        this.repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/api/persons/{id}")
    public ResponseEntity<Person> updatePersonById(@RequestBody Person updatedPerson,
                                                   @PathVariable Long id) {
        Person originalPerson = this.repository.findById(id).orElse(null);
        if (originalPerson == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        if (updatedPerson.getName() == null || updatedPerson.getAge() == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        originalPerson.setName(updatedPerson.getName());
        originalPerson.setAge(updatedPerson.getAge());

        this.repository.save(originalPerson);
        return ResponseEntity.ok(originalPerson);
    }
}
