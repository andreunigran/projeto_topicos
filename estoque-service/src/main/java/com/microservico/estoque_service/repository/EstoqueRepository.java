package com.microservico.estoque_service.repository;

import com.microservico.estoque_service.entity.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
}