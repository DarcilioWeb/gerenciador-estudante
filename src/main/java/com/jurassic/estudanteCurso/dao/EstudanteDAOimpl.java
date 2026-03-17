package com.jurassic.estudanteCurso.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.jurassic.estudanteCurso.entity.Estudante;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class EstudanteDAOimpl implements EstudanteDAO {

    private final EntityManager entityManager;

    @Transactional
    @Override
    public void save(Estudante estudante) {
        entityManager.persist(estudante);
    }
    
    @Override
    public Estudante findById(Long id){
        return entityManager.find(Estudante.class, id);
    }

    @Transactional
    @Override
    public List<Estudante> findAll() {
        TypedQuery<Estudante> theQuery = entityManager.createQuery("FROM Estudante", Estudante.class);
        return theQuery.getResultList();
    }

    @Transactional
    @Override
    public List<Estudante> findByLastName(String UltimoNome) {
        TypedQuery<Estudante> theQuery = entityManager.createQuery("FROM Estudante WHERE ultimoNome=:theData", Estudante.class);
        theQuery.setParameter("theData", UltimoNome);
        return theQuery.getResultList();
    }

    @Transactional
    @Override
    public void update(Estudante estudante) {
        entityManager.merge(estudante);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Estudante estudanteRemovido = findById(id);
        entityManager.remove(estudanteRemovido);
    }

    @Override
    @Transactional
    public int deleteAll() {
        int numRowDeleted = entityManager.createQuery("DELETE FROM Estudante").executeUpdate();
        return numRowDeleted;
    }

}
