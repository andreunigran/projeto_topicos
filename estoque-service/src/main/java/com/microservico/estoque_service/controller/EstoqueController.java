package com.microservico.estoque_service.controller;

import com.microservico.estoque_service.entity.Estoque;
import com.microservico.estoque_service.service.EstoqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estoque")
@RequiredArgsConstructor
public class EstoqueController {

    private final EstoqueService service;

    @GetMapping
    public List<Estoque> listar() {
        return service.listar();
    }

    @PostMapping
    public Estoque salvar(@RequestBody Estoque estoque) {
        return service.salvar(estoque);
    }
}