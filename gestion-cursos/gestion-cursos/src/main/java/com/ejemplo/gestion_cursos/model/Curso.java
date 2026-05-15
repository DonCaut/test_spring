package com.ejemplo.gestion_cursos.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data // Esto crea Getters, Setters y Constructores automáticamente
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String profesor;
    private int duracionHoras;
}