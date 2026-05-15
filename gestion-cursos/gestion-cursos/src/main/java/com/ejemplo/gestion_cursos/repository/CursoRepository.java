package com.ejemplo.gestion_cursos.repository;

import com.ejemplo.gestion_cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    // No necesitas escribir nada aquí, Spring ya sabe hacer el CRUD
}