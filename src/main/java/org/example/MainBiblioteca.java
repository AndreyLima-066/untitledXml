package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainBiblioteca {
    
    private static final BibliotecaManager manager = new BibliotecaManager("biblioteca.xml");
    private static final Scanner scanner = new Scanner(System.in);
    private static Biblioteca biblioteca;
    
    public static void main(String[] args) {
        biblioteca = manager.carregar();
        System.out.println("Bem-vindo ao Gerenciador de Java.Biblioteca!");
        System.out.println(biblioteca.getLivros().size() + " Livro(s) carregando(s).");
        
        int opcao = 0;
        while (opcao != 3) {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpa o buffer
                
                switch (opcao) {
                    case 1: adicionarLivro(); break;
                    case 2: ListarLivro(); break;
                    case 3: System.out.println("Salvando e saindo..."); break;
                    default: System.out.println("Opção invalida!"); break;
                }
            } catch (InputMismatchException e ) {
                System.out.println("Erro: Por favor, digite um número. ");
                scanner.nextLine(); 
            }
        }
        
        manager.salvar(biblioteca);
        System.out.println("Java.Biblioteca salva em 'biblioteca.xml'. Até mais!");
        scanner.close();
    }

    private static void ListarLivro() {
        
    }

    private static void exibirMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Adicionar novo livro");
        System.out.println("2. Listar todos os livros");
        System.out.println("3. Sair e Salvar");
        System.out.println("Escolha uma opção:");
        
    }
    
    private static void adicionarLivro() {
        System.out.println("\n--- Adicionar Java.Livro ---");
        try {
            System.out.println("Título: ");
            String titulo = scanner.nextLine();
            System.out.println("Autor: ");
            String autor = scanner.nextLine();
            System.out.println("Ano de Publicação: ");
            int ano = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer
            
            biblioteca.getLivros().add(new Livro(titulo, autor, ano));
            System.out.println("Java.Livro adicionado com sucesso!");
            
        } catch (InputMismatchException e) {
            System.out.println("Erro: O ano deve ser um número.");
            scanner.nextLine(); // Limpa o buffer
        }
    }
    
    private static void listarLivros() {
        System.out.println("\n--- Livros na Java.Biblioteca ---");
        if (biblioteca.getLivros().isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            biblioteca.getLivros().forEach(System.out::println);
        }
    }
}