package ru.netology.SpringBoot.Repository;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import ru.netology.SpringBoot.Persons;

import java.util.List;

@org.springframework.stereotype.Repository
public class Repository {

    @PersistenceContext
    EntityManager entityManager;


//    List<Persons> listPersons;
//    public Entity getPersonsByCity(String city) {
//        listPersons = entityManager.find(Persons.class, city);
//        Persons p = entityManager.find(Persons.class, city);
//
//        System.out.println(p.toString());
//
//        return (Entity) p;
//    }
}
