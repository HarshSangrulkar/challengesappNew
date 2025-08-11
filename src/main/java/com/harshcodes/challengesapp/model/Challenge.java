package com.harshcodes.challengesapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity // This annotation marks the class as a JPA entity
@Data // Lombok annotation to generate getters, setters, toString, equals, and hashCode methods
@NoArgsConstructor // Lombok annotation to generate a no-args constructor
@AllArgsConstructor    // Lombok annotation to generate a constructor with all fields
@Builder // Lombok annotation to provide a builder pattern for the class
public class Challenge {

    @Id // This annotation specifies the primary key of the entity
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Auto-increment primary key.
    private Long id;

    private String title;
    private String description;
    private String month; // e.g. "January"
}