package ru.netology.SpringBoot;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.format.SignStyle;


@Entity
public class Persons {
    @Id
    private String name;
    @Id
    private String surname;
    @Id
    private int age;
    private String phone_number;
    private String city_of_living;
}
