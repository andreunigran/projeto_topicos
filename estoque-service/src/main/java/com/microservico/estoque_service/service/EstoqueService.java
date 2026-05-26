package com.microservico.estoque_service.service;

import com.microservico.estoque_service.entity.Estoque;
import com.microservico.estoque_service.repository.EstoqueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstoqueService {

    private final EstoqueRepository repository;

    public List<Estoque> listar() {
        return repository.findAll();
    }

    public Estoque salvar(Estoque estoque) {
        return repository.save(estoque);
    }
}