public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        livro livro1 = new livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954, 120.0, true);
        livro livro2 = new livro("Dom Casmurro", "Machado de Assis", 1899, 45.0, true);

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);

        biblioteca.listarLivrosDisponiveis();

        livro buscado = biblioteca.buscarLivroPorTitulo("Dom Casmurro");
        if (buscado != null) {
            buscado.emprestar();
        }

        biblioteca.listarLivrosDisponiveis();

        System.out.println("Valor total dos livros: R$ " + biblioteca.calcularValorTotal());
    }
}