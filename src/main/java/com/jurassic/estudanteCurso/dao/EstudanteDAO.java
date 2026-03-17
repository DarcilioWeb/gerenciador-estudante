package com.jurassic.estudanteCurso.dao;

import java.util.List;

import com.jurassic.estudanteCurso.entity.Estudante;

public interface EstudanteDAO {
    
    void save(Estudante estudante);

    Estudante findById(Long id);

    List<Estudante> findAll();

    List<Estudante> findByLastName(String UltimoNome);

    void update(Estudante estudante);

    void delete(Long id);

    int deleteAll();

}
