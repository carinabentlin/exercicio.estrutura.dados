package Exercicio_estrutura_dados;

//Atividade 02 – Pilha
// Collection Stack (Pilha) de Objetos string, 

import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.Deque;
public class Exercicio2 {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);

	    Deque<String> pilha = new ArrayDeque<String>();
	    
	    while (true) {
            System.out.print("""
                \n********** MENU BIBLIOTECA LIVRO VOADOR **********
                1 - Adicionar Livro na pilha
                2 - Listar todos os Livros
                3 - Retirar Livro da pilha
                0 - Sair
                *******************************
                Escolha: """);

            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            if (opcao == 0) {
                System.out.println("\nPrograma Finalizado!");
                break;
            }

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o nome do Livro: ");
                    pilha.push(sc.nextLine());
                    System.out.println("Livro adicionado! Pilha: " + pilha);
                }
                case 2 -> {
                    if (pilha.isEmpty()) System.out.println("A Pilha está vazia!");
                    else pilha.forEach(System.out::println);
                }
                case 3 -> {
                    if (pilha.isEmpty()) System.out.println("A Pilha está vazia!");
                    else System.out.println("Livro removido: " + pilha.pop());
                }
                default -> System.out.println("Opção inválida!");
            }
        }
        sc.close();
    }
}

	