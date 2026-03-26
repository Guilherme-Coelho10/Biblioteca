public class Biblioteca{
    private Livro[] livros;
    private int totalDeLivros;

    Biblioteca(int capacidade){
        this.livros = new Livro[capacidade];
        this.totalDeLivros = 0;
    }

    public int getTotalDeLivros(){
        return totalDeLivros;
    }

    public void adiciona(Livro book){
        for (int i = 0; i < livros.length; i++){
            if (livros[i] == null){
                livros[i] = book;
                totalDeLivros++;
                break;
            }
        }
    }

    public void buscarPorTitular(String titulo){
        for (int i = 0; i < livros.length; i++){
            if (livros[i] != null){
                livros[i].infosDoLivro();
            }
        }
    }
}