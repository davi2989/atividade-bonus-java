package br.ulbra.exerArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class AtividadeBonus {

    private ArrayList<Integer> listaNumeros;

    public AtividadeBonus() {
        listaNumeros = new ArrayList<>();
    }

    public void adicionarNumero(int num) {
        listaNumeros.add(num);
        System.out.println("Número adicionado!");
    }

    public void listarNumeros() {
        System.out.println("Lista: " + listaNumeros);
    }

    public void listarPares() {
        System.out.println("Números pares:");
        for (int n : listaNumeros) {
            if (n % 2 == 0) {
                System.out.println(n);
            }
        }
    }

    public void listarImpares() {
        System.out.println("Números ímpares:");
        for (int n : listaNumeros) {
            if (n % 2 != 0) {
                System.out.println(n);
            }
        }
    }

    public void atualizarNumero(int indice, int novoNumero) {
        listaNumeros.set(indice, novoNumero);
        System.out.println("Número atualizado!");
    }

    public void deletarNumero(int indice) {
        listaNumeros.remove(indice);
        System.out.println("Número removido!");
    }

    public void buscarNumero(int num) {
        if (listaNumeros.contains(num)) {
            System.out.println("Número encontrado!");
        } else {
            System.out.println("Número não encontrado.");
        }
    }

    public void calcularMedia() {
        if (listaNumeros.isEmpty()) {
            System.out.println("Lista vazia.");
            return;
        }

        double soma = 0;
        for (int n : listaNumeros) {
            soma += n;
        }

        System.out.println("Média: " + (soma / listaNumeros.size()));
    }

    public void maiorMenor() {
        if (listaNumeros.isEmpty()) {
            System.out.println("Lista vazia.");
            return;
        }

        System.out.println("Maior número: " + Collections.max(listaNumeros));
        System.out.println("Menor número: " + Collections.min(listaNumeros));
    }

    public void ordenarCrescente() {
        Collections.sort(listaNumeros);
        System.out.println("Lista ordenada: " + listaNumeros);
    }

    public void ordenarDecrescente() {
        Collections.sort(listaNumeros, Collections.reverseOrder());
        System.out.println("Lista ordenada decrescente: " + listaNumeros);
    }
}
