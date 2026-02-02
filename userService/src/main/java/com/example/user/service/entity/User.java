package com.example.user.service.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @Column(name = "ID")
    private String userId;

    @Column(name = "NAME",unique = true)
    private String name;

    @Column(name = "EMAIL",unique = true)
    private String email;

    @Column(name = "ABOUT")
    private String about;

    @Transient //not save in db
    private List<Rating> ratings=new ArrayList<>();
// hum dusre microservices se fetch krenge rating



}
