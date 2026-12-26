package com.workintech.s18d4.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "address")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String street;

    @Column(name = "no")
    private Integer no;

    private String city;

    private String country;

    private String description;

    @OneToOne(mappedBy = "address")
    @JsonBackReference("customer-address")
    private Customer customer;
}