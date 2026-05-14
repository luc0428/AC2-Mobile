package com.example.ac2;

import java.util.Date;

public class Treino {

    private String id;
    private String nome;
    private String atividade;
    private Date data;
    private String intensidade;
    private Boolean concluido;
    private Double duracao;

    public Treino() {}

    public Treino(String id, String nome, String atividade, Boolean concluido, Double duracao, String intensidade, Date data) {
        this.id = id;
        this.nome = nome;
        this.atividade = atividade;
        this.concluido = concluido;
        this.duracao = duracao;
        this.intensidade = intensidade;
        this.data = data;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Boolean getConcluido() {
        return concluido;
    }

    public void setConcluido(Boolean concluido) {
        this.concluido = concluido;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIntensidade() {
        return intensidade;
    }

    public void setIntensidade(String intensidade) {
        this.intensidade = intensidade;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getAtividade() {
        return atividade;
    }

    public void setAtividade(String atividade) {
        this.atividade = atividade;
    }

    public Double getDuracao() {
        return duracao;
    }

    public void setDuracao(Double durcao) {
        this.duracao = durcao;
    }
}
