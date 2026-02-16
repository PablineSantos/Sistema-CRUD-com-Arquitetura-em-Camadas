package repository;

import entity.Livro;

import java.util.*;


public class LivroRepositoryMemoria implements LivroRepository{
    private final Map<Integer, Livro> livros = new HashMap<>();
    private  int posicao = 0;
    @Override
    public Livro salvar(Livro livro) {
        if(livro== null){
            System.out.printf("Livro nulo não pode ser salvo");
            return null;
        }

        livros.put(posicao ,livro);
        posicao++;
        return livro;

    }

    @Override
    public List<Livro> listarTodos() {
        return new ArrayList<>(livros.values());
    }

    @Override
    public Livro  buscarPorId(int id) {
        return livros.get(id);
    }

    @Override
    public Livro buscarPorIsbn(String isbn) {
        return livros.values().stream()
                .filter(livro -> isbn.equals(livro.getIsbn()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean atualizar(Livro livro) {
        if(livro == null || !livros.containsKey(livro.getId())){
            System.out.printf("Livro nulo ou id inválido não pode ser atualizado");
            return false;
        }
        livros.put(livro.getId(), livro);
        return true;
    }

    @Override
    public boolean deletar(int id) {
        livros.remove(id);
        return true;
    }

    @Override
    public int contar() {
        return livros.size();
    }
}
