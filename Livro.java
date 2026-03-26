public class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String title, String autor){
        this.titulo = title;
        this.autor = autor;
        this.disponivel = true;
    }
        

    public String getTitulo(){
        return this.titulo;
    }

    public void devolver(){
        if (!this.disponivel){
            this.disponivel = true;
        } else{
            System.out.println("O livro já está na prateleira.");
        }
    }

    public void emprestar(){
        if (this.disponivel){
        this.disponivel = false;
        } else {
            System.out.println("O livro já está emprestado.");
        }
    }

    public void infosDoLivro(){
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Disponiblidade: " + this.disponivel);
    }
}