package com.jurassic.estudanteCurso.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "student")
public class Estudante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String primeiroNome;

    @Column(name = "last_name")
    private String ultimoNome;

    private String email;

    public Estudante(String primeiroNome, String ultimoNome, String email) {
        this.primeiroNome = primeiroNome;
        this.ultimoNome = ultimoNome;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Estudante{" +
                "id=" + getId() +
                ", firstName='" + getPrimeiroNome() + '\'' +
                ", lastName='" + getUltimoNome() + '\'' +
                ", email='" + getEmail() + '\'' +
                '}';
    }

}
