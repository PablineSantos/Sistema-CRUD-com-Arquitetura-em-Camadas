package controller;

import entity.Livro;
import service.LivroService;

import java.util.Scanner;

public class LivroController {

    private final LivroService service;
    private final Scanner scanner = new Scanner(System.in);

    public LivroController(LivroService service) {
        this.service = service;
    }

    public void iniciarMenu() {

        while (true) {
            System.out.println("\n=== MENU LIVROS ===");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Listar Livros");
            System.out.println("3. Buscar Livro por ID");
            System.out.println("4. Atualizar Livro");
            System.out.println("5. Marcar como Indisponível");
            System.out.println("6. Marcar como Disponível");
            System.out.println("7. Remover Livro");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao;
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException exceptionNumeroInvalido) {
                System.out.println("Opção inválida.");
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;
                case 2:
                    listarLivros();
                    break;
                case 3:
                    buscarLivroPorId();
                    break;
                case 4:
                    atualizarLivro();
                    break;
                case 5:
                    marcarComoIndisponivel();
                    break;
                case 6:
                    marcarComoDisponivel();
                    break;
                case 7:
                    removerLivro();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    private void cadastrarLivro() {
        try {
            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            System.out.print("Autor: ");
            String autor = scanner.nextLine();

            System.out.print("ISBN: ");
            String isbn = scanner.nextLine();

            System.out.print("Ano: ");
            int ano = Integer.parseInt(scanner.nextLine());

            Livro livro = service.cadastrarLivro(titulo, autor, isbn, ano, true);

            System.out.println("Livro cadastrado: " + livro);

        } catch (Exception exceptionErroCadastro) {
            System.out.println("Erro: " + exceptionErroCadastro.getMessage());
        }
    }

    private void listarLivros() {
        Livro[] livros = service.listarLivros();

        if (livros.length == 0) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    private void buscarLivroPorId() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            Livro livro = service.buscarPorId(id);
            System.out.println("Livro encontrado: " + livro);

        } catch (Exception exceptionErroBusca) {
            System.out.println("Erro: " + exceptionErroBusca.getMessage());
        }
    }

    private void atualizarLivro() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Novo título: ");
            String titulo = scanner.nextLine();

            System.out.print("Novo autor: ");
            String autor = scanner.nextLine();

            System.out.print("Novo ISBN: ");
            String isbn = scanner.nextLine();

            System.out.print("Novo ano: ");
            int ano = Integer.parseInt(scanner.nextLine());

            System.out.print("Disponível (true/false): ");
            boolean disponivel = Boolean.parseBoolean(scanner.nextLine());

            service.atualizarLivro(id, titulo, autor, isbn, ano, disponivel);

            System.out.println("Livro atualizado.");

        } catch (Exception exceptionErroAtualizacao) {
            System.out.println("Erro: " + exceptionErroAtualizacao.getMessage());
        }
    }

    private void removerLivro() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            service.removerLivro(id);
            System.out.println("Livro removido.");

        } catch (Exception exceptionErroRemocao) {
            System.out.println("Erro: " + exceptionErroRemocao.getMessage());
        }
    }

    private void marcarComoIndisponivel() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            service.marcarComoIndisponivel(id);
            System.out.println("Livro marcado como indisponível.");

        } catch (Exception exceptionErroIndisponivel) {
            System.out.println("Erro: " + exceptionErroIndisponivel.getMessage());
        }
    }

    private void marcarComoDisponivel() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            service.marcarComoDisponivel(id);
            System.out.println("Livro marcado como disponível.");

        } catch (Exception exceptionErroDisponivel) {
            System.out.println("Erro: " + exceptionErroDisponivel.getMessage());
        }
    }

}
