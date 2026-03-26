import java.util.Scanner;
public class Programa {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Os ventos uivantes", "Ulisses Fraga");
        Livro livro2 = new Livro("Antartica: o deserto congelado", "Chris Gray");
        Livro livro3 = new Livro("A escuridão da solidão", "Fernanda Rossi");

        Scanner leitor = new Scanner(System.in);
        System.out.print("Informe a capacidade de livros da biblioteca: ");
        int cap = leitor.nextInt();


        Biblioteca biblioteca = new Biblioteca(cap);
        biblioteca.adiciona(livro1);
        biblioteca.adiciona(livro3);
        biblioteca.adiciona(livro2);

        

        System.out.println(biblioteca.getTotalDeLivros());
        leitor.close();
    }
}
