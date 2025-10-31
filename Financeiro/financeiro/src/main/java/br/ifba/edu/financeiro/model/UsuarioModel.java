package br.ifba.edu.financeiro.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="usuario")

public class UsuarioModel {

    public UsuarioModel() {
        
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="cpf", nullable = false, unique = true)
    private String cpf;

    @Column(name="nome", nullable = false)
    private String nome;

    @Column(name="dt_nasc")
    private Date dt_nasc;

    @Column(name="senha")
    private String senha;

    public UsuarioModel(Long id, String cpf, String nome, Date dt_nasc, String senha) {
        this.id = id;
        this.cpf = cpf;
        this.nome = nome;
        this.dt_nasc = dt_nasc;
        this.senha = senha;
    }

    public UsuarioModel(String cpf, String nome, String senha) {
        this.cpf = cpf;
        this.nome = nome;
        this.senha = senha;
    }

}
