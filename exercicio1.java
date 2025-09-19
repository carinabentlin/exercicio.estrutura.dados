//Atividade 01 – Fila - Estrutura de Dados, 18/9
//Organizar uma fila por ordem de chegada dos Clientes de um Banco - menu interativo para adicionar, listar e retirar clientes da fila

package Exercicio_estrutura_dados;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<String> fila = new LinkedList<String>();  

        int opcao = -1;

        while (opcao != 0) {
            // opções do menu
        	System.out.println("Cacá Bank - Menu:");
            System.out.println("1 - Adicionar Cliente na Fila");
            System.out.println("2 - Listar todos os Clientes");
            System.out.println("3 - Retirar Cliente da Fila");
            System.out.println("0 - Sair");
            System.out.print("Digite uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();  

            switch (opcao) {
                case 1:  
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    fila.add(nome);
                    System.out.println("Cliente Adicionado!");
                    break;
                
                case 2:  
                    if (fila.isEmpty()) {
                        System.out.println("A Fila está vazia!");
                    } else {
                        System.out.println("Lista de Clientes na Fila:");
                        for (String cliente : fila) {
                            System.out.println(cliente);
                        }
                    }
                    break;

                case 3:  
                    if (fila.isEmpty()) {
                        System.out.println("A Fila está vazia!");
                    } else {
                        String retirado = fila.remove();
                        System.out.println("O Cliente " + retirado + " foi Chamado!");
                    }
                    break;

                case 0:  
                    System.out.println("Programa Finalizado!");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
          }
             }

        scanner.close();
   }
}
