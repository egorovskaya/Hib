package ru.netology.SpringBoot.Controller;

import jakarta.persistence.Entity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.netology.SpringBoot.Repository.Repository;

@org.springframework.stereotype.Controller
@RequestMapping
public class Controller {
    Repository repository;

    public Controller(Repository repository) {
        this.repository = repository;
    }

    @GetMapping("/persons/by-city")
    public Entity getCity(@RequestParam String city) {
        return repository.getPersonsByCity(city);
    }

}
