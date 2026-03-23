package app;

import java.util.Scanner;
import model.Passarinho;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Passarinho passarinho = null;

        while (true) {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Criar um novo passarinho");
            System.out.println("2 - Ver detalhes do passarinho");
            System.out.println("3 - Sair");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Digite o nome do passarinho: ");
                String nome = scanner.nextLine();
                System.out.print("Digite a espécie do passarinho: ");
                String especie = scanner.nextLine();
                System.out.print("Digite a idade do passarinho: ");
                int idade = scanner.nextInt();
                scanner.nextLine();
                passarinho = new Passarinho(nome, especie, idade);
                System.out.println("Passarinho criado com sucesso!");
            } 
            else if (opcao == 2) {
                if (passarinho != null) {
                    System.out.println("Detalhes do Passarinho:");
                    System.out.println(passarinho.toString());
                } else {
                    System.out.println("Nenhum passarinho criado ainda.");
                }
            } 
            else if (opcao == 3) {
                System.out.println("Saindo...");
                scanner.close();
                break;
            } 
            else {
                System.out.println("Opção inválida, tente novamente.");
            }
        }
    }
}