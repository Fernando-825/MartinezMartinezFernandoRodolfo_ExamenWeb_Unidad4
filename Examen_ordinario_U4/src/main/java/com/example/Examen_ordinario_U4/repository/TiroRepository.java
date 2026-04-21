package com.example.Examen_ordinario_U4.repository;

import com.example.Examen_ordinario_U4.entity.Tiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiroRepository extends JpaRepository<Tiro, Long> {
}
