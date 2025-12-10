package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Filme completo = new Filme(
                1,
                "Interestelar",
                "Christopher Nolan",
                169,
                "Um grupo de astronautas viaja através de um buraco de minhoca..."
        );

        BD.addFilme(completo);

        FilmeProxy filme = new FilmeProxy(1, "Interestelar");

        System.out.println("Título: " + filme.getTitulo());

        // carregamento ocorre só agora!
        System.out.println("Diretor: " + filme.getDiretor());
        System.out.println("Duração: " + filme.getDuracaoMinutos());
        System.out.println("Sinopse: " + filme.getSinopse());
    }
}