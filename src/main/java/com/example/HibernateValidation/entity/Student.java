package com.example.HibernateValidation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity(name = "student_data")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @NotEmpty
    @Size(min = 3, max = 10, message = "First name should be at least 3 character and max 10 character")
    private String firstName;

    @NotEmpty
    @Size(min = 3,max = 10, message = "First name should be at least 3 character and max 10 character")
    private String lastName;

    @Email(message = "Email should be in proper formate")
    private String email;
}
