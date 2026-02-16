package service;

import entity.Livro;
import repository.LivroRepository;
import repository.LivroRepositoryMemoria;

public class LivroService {
    private final LivroRepository repository;
    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public Livro cadastrarLivro(String titulo, String autor, String isbn, int anoPublicacao, boolean disponivel) {
        Livro livro = new Livro(titulo, autor, isbn, anoPublicacao, disponivel);
        return repository.salvar(livro);
    }

    public Livro[] listarLivros() {
        return repository.listarTodos().toArray(new Livro[0]);
    }

    public Livro buscarPorId(int id) {
        Livro livro = repository.buscarPorId(id);
        if (livro == null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        return repository.buscarPorId(id);
    }

    public boolean atualizarLivro(int id,String titulo, String autor, String isbn, int anoPublicacao, boolean disponivel){
        Livro livro = repository.buscarPorId(id);
        if (livro == null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        return repository.atualizar(new Livro(titulo, autor, isbn, anoPublicacao, disponivel));
    }

    public boolean removerLivro(int id){
        Livro livro = repository.buscarPorId(id);
        if (livro == null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        return repository.deletar(id);
    }
    public boolean marcarComoIndisponivel(int id){
        Livro livro = repository.buscarPorId(id);
        if(livro== null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        livro.setDisponivel(false);
        return repository.atualizar(livro);
    }

    public boolean marcarComoDisponivel(int id){
        Livro livro = repository.buscarPorId(id);
        if(livro== null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        livro.setDisponivel(true);
        return repository.atualizar(livro);
    }

// Métodos com regras de negócio:
// - cadastrarLivro()
// - listarLivros()
// - buscarLivroPorId()
// - atualizarLivro()
// - removerLivro()
// - marcarComoIndisponivel()
// - marcarComoDisponivel()
}
