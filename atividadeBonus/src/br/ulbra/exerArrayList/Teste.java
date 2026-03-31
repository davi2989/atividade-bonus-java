package br.ulbra.exerArrayList;

import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
        
        Scanner ler = new Scanner(System.in);
        AtividadeBonus lista = new AtividadeBonus();

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Adicionar Número");
            System.out.println("2 - Listar Números");
            System.out.println("3 - Listar Pares");
            System.out.println("4 - Listar Ímpares");
            System.out.println("5 - Atualizar Número");
            System.out.println("6 - Deletar Número");
            System.out.println("7 - Buscar Número");
            System.out.println("8 - Exibir Média");
            System.out.println("9 - Maior e Menor");
            System.out.println("10 - Ordenar Crescente");
            System.out.println("11 - Ordenar Decrescente");
            System.out.println("0 - Sair");

            opcao = ler.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Número: ");
                    lista.adicionarNumero(ler.nextInt());
                    break;

                case 2:
                    lista.listarNumeros();
                    break;

                case 3:
                    lista.listarPares();
                    break;

                case 4:
                    lista.listarImpares();
                    break;

                case 5:
                    System.out.print("Índice: ");
                    int i = ler.nextInt();
                    System.out.print("Novo número: ");
                    lista.atualizarNumero(i, ler.nextInt());
                    break;

                case 6:
                    System.out.print("Índice: ");
                    lista.deletarNumero(ler.nextInt());
                    break;

                case 7:
                    System.out.print("Número: ");
                    lista.buscarNumero(ler.nextInt());
                    break;

                case 8:
                    lista.calcularMedia();
                    break;

                case 9:
                    lista.maiorMenor();
                    break;

                case 10:
                    lista.ordenarCrescente();
                    break;

                case 11:
                    lista.ordenarDecrescente();
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        } while (opcao != 0);

       
    }
}
    

