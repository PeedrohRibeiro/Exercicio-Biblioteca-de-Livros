public class Biblioteca {
    private livro[] livros;
    private int quantidadeLivros;

    public Biblioteca() {
        livros = new livro[10];
        quantidadeLivros = 0;
    }

    public void adicionarLivro(livro livro) {
        if (quantidadeLivros < livros.length) {
            livros[quantidadeLivros] = livro;
            quantidadeLivros++;
            System.out.println("Livro adicionado com sucesso!");
        } else {
            System.out.println("Biblioteca cheia! Não é possível adicionar mais livros.");
        }
    }

    public livro buscarLivroPorTitulo(String titulo) {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }

    public void listarLivrosDisponiveis() {
        System.out.println("Livros disponíveis:");
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].isDisponivel()) {
                System.out.println(livros[i].getTitulo() + " - " + livros[i].getAutor());
            }
        }
    }

    public double calcularValorTotal() {
        double total = 0;
        for (int i = 0; i < quantidadeLivros; i++) {
            total += livros[i].getPreco();
        }
        return total;
    }
}