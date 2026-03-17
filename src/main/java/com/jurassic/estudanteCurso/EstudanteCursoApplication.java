package com.jurassic.estudanteCurso;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.jurassic.estudanteCurso.dao.EstudanteDAO;
import com.jurassic.estudanteCurso.entity.Estudante;

@SpringBootApplication
public class EstudanteCursoApplication {

	public static void main(String[] args) {
		SpringApplication.run(EstudanteCursoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(EstudanteDAO estudanteDAO) {

		return runner -> {
			//createEstudante(estudanteDAO);
			createMultipleEstudante(estudanteDAO);
			//readStudent(estudanteDAO);
			//queryForEstudantes(estudanteDAO);
			//queryForEstudantesPorUltimoNome(estudanteDAO);
			//updateEstudante(estudanteDAO);
			//deleteEstudante(estudanteDAO);
			//deleteAllEstudante(estudanteDAO);
		};
	}

	public void deleteAllEstudante(EstudanteDAO estudanteDAO) {
		int numRowDeleted = estudanteDAO.deleteAll();
		System.out.println(numRowDeleted);
	}

	public void deleteEstudante(EstudanteDAO estudanteDAO) {
		long estudanteId = 43;
		estudanteDAO.delete(estudanteId);
	}

	public void updateEstudante(EstudanteDAO estudanteDAO) {
		long estudanteId = 1;
		Estudante estudante = estudanteDAO.findById(estudanteId);
		estudante.setPrimeiroNome("Fabio");
		estudante.setEmail("fabio@email.com");
		estudanteDAO.update(estudante);
		System.out.println(estudante);
	}

	public void queryForEstudantesPorUltimoNome(EstudanteDAO estudanteDAO) {
		List<Estudante> tempEstudantes = estudanteDAO.findByLastName("gomes");
		for (Estudante tempEstudante : tempEstudantes){
			System.out.println(tempEstudante);
		}
	}

	public void queryForEstudantes(EstudanteDAO estudanteDAO) {
		List<Estudante> tempEstudantes = estudanteDAO.findAll();
		for (Estudante tempEstudante : tempEstudantes){
			System.out.println(tempEstudante);
		}
	}

	public void createMultipleEstudante(EstudanteDAO estudanteDAO) {
		Estudante tempEstudante1 = new Estudante("Darcilio", "Gomes", "raquel@email.com");
		Estudante tempEstudante2 = new Estudante("Ressu", "Araujo", "raquel@email.com");
		Estudante tempEstudante3 = new Estudante("Linda", "Socorro", "raquel@email.com");

		estudanteDAO.save(tempEstudante1);
		estudanteDAO.save(tempEstudante2);
		estudanteDAO.save(tempEstudante3);

		System.out.println("isso aqui é so para eu poder achar no meio dos logs insanos "+tempEstudante1.getId());
		System.out.println("isso aqui é so para eu poder achar no meio dos logs insanos "+tempEstudante2.getId());
		System.out.println("isso aqui é so para eu poder achar no meio dos logs insanos "+tempEstudante3.getId());
	}

	public void createEstudante(EstudanteDAO estudanteDAO){
		Estudante tempEstudante = new Estudante("Raquel", "Daniela", "raquel@email.com");

		estudanteDAO.save(tempEstudante);

		System.out.println("isso aqui é so para eu poder achar no meio dos logs insanos "+tempEstudante.getId());
	}

	public void readStudent(EstudanteDAO estudanteDAO){
		Estudante tempEstudante1 = new Estudante("Darcilio", "Gomes", "raquel@email.com");
		estudanteDAO.save(tempEstudante1);
		Long id = tempEstudante1.getId();
		Estudante myEstudante = estudanteDAO.findById(id);
		System.out.println(myEstudante);
	}
}
