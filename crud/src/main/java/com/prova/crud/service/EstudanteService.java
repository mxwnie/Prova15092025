package com.prova.crud.service;

import com.prova.crud.model.Estudante;
import com.prova.crud.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudanteService {
    @Autowired
    private EstudanteRepository estudanteRepository;

    public Estudante cadastrarEstudante(Estudante estudante){
        return estudanteRepository.save(estudante);
    }
    public List<Estudante> listarEstudante(){
        return estudanteRepository.findAll();
    }

    public void deletarEstudante(Long id){
        estudanteRepository.deleteById(id);
    }

}
