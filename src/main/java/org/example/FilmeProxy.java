package org.example;

public class FilmeProxy {

    private int id;
    private String titulo;

    private Filme filmeReal; // lazy loading

    public FilmeProxy(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    private Filme carregarFilmeReal() {
        if (filmeReal == null) {
            filmeReal = BD.getFilme(id);
        }
        return filmeReal;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDiretor() {
        return carregarFilmeReal().getDiretor();
    }

    public int getDuracaoMinutos() {
        return carregarFilmeReal().getDuracaoMinutos();
    }

    public String getSinopse() {
        return carregarFilmeReal().getSinopse();
    }
}