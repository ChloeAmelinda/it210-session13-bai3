package org.example.hw3.model;

import jakarta.persistence.*;

@Entity
public class PrescriptionDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicineName;
  

    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;
}