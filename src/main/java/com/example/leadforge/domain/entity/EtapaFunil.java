package com.example.leadforge.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_etapa_funil")
public class EtapaFunil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private Integer Ordem;

    @Column(nullable = false)
    private Integer probabilidade;

    public EtapaFunil() {
    }

    public EtapaFunil(Long id, String nome, Integer ordem, Integer probabilidade) {
        this.id = id;
        this.nome = nome;
        Ordem = ordem;
        this.probabilidade = probabilidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getOrdem() {
        return Ordem;
    }

    public void setOrdem(Integer ordem) {
        Ordem = ordem;
    }

    public Integer getProbabilidade() {
        return probabilidade;
    }

    public void setProbabilidade(Integer probabilidade) {
        this.probabilidade = probabilidade;
    }
}
