package com.prova.crud.controller;

import com.prova.crud.model.Estudante;
import com.prova.crud.service.EstudanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/")
public class EstudanteController {
    @Autowired
    private EstudanteService estudanteService;

    @PostMapping
    public Estudante cadastrarEstudante(@RequestBody Estudante estudante){
        return estudanteService.cadastrarEstudante(estudante);
    }
    @GetMapping
    private List<Estudante> listarEstudante(){
        return estudanteService.listarEstudante();
    }
    @DeleteMapping("/{id}")
    public void deletarEstudante(@PathVariable Long id){
        estudanteService.deletarEstudante(id);
    }
}
