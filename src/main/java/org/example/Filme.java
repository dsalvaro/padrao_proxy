package org.example;

public class Filme {

    private int id;
    private String titulo;
    private String diretor;
    private int duracaoMinutos;
    private String sinopse;

    public Filme(int id, String titulo, String diretor, int duracaoMinutos, String sinopse) {
        this.id = id;
        this.titulo = titulo;
        this.diretor = diretor;
        this.duracaoMinutos = duracaoMinutos;
        this.sinopse = sinopse;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public String getSinopse() {
        return sinopse;
    }
}
