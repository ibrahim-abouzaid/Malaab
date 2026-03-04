package com.ITS.Malaab.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "Role")
@Setter
@Getter
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID role_id;
    private String name;
    @ManyToMany(mappedBy = "roles")
    private Set<User> users=new HashSet<>();
}
