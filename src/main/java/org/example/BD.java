package org.example;

import java.util.HashMap;
import java.util.Map;

public class BD {

    private static Map<Integer, Filme> filmes = new HashMap<>();

    public static Filme getFilme(Integer id) {
        return filmes.get(id);
    }

    public static void addFilme(Filme filme) {
        filmes.put(filme.getId(), filme);
    }
}
