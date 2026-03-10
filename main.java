import java.util.Scanner;
import java.util.ArrayList;

public class main {
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static ArrayList<Livros> livros = new ArrayList<>();

    public static void cadastrarUsuario(Scanner sc) {
        System.out.println("Digite o nome do usuario: ");
        String nome = sc.nextLine();

        usuarios.add(new Usuario(nome));
        System.out.println("Usuario cadastrado");
    }

    public static void cadastrarLivro(Scanner sc) {
        System.out.println("Digite o titulo do livro: ");
        String titulo = sc.nextLine();

        livros.add(new Livros(titulo));
        System.out.println("Livro cadastrado");
    }

    public static void listarUsuario() {
        if (usuarios.size() == 0) {
            System.out.println("Nenhum usuario cadastrado");
        } else {
            for (Usuario usuario : usuarios) {
                System.out.println("ID: " + usuario.id + " | Nome: " + usuario.nome);
            }
        }
    }

    public static void listarLivros() {
        if (livros.size() == 0) {
            System.out.println("Nenhum livro cadastrado");
        }

        for (int i = 0; i < livros.size(); i++) {
            Livros livro = livros.get(i);

            if (livro.emprestar) {
                System.out.println((i+1) + " | " + livro.titulo + " | Emprestado para id " + livro.usuarioid);
            } else {
                System.out.println((i+1) + " | " + livro.titulo + " | Disponível");
            }
        }
    }

    public static void emprestarLivro(Scanner sc) {
        listarLivros();
        System.out.println("Digite o numero do livro");
        int livronumero = sc.nextInt();
        sc.nextLine();

        Livros livro = livros.get(livronumero);

        if (livro.emprestar) {
            System.out.println("Livro ja esta emprestado");
        } else {
            listarUsuario();
            System.out.println("Digite o seu id de usuario");
            String usuarioid = sc.nextLine();

            livro.emprestar = true;
            livro.usuarioid = usuarioid;
            System.out.println("voce pegou o livro emprestado");
        }
    }

    public static void devolverLivro(Scanner sc) {
        listarLivros();
        System.out.println("Digite o numero do livro");
        int livronumero = sc.nextInt();
        sc.nextLine();

        Livros livro = livros.get(livronumero);

        if(!livro.emprestar) {
            System.out.println("Livro ja esta disponivel");
        } else {
            livro.emprestar = false;
            livro.usuarioid = null;
            System.out.println("voce devolveu o livro");           
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opção;

        do {
            System.out.println("---Biblioteca games123 oficial---");
            System.out.println("Digite: 1 para cadastrar usuario");
            System.out.println("Digite: 2 para cadastrar livro");
            System.out.println("Digite: 3 para listar usuarios");
            System.out.println("Digite: 4 para listar livros");
            System.out.println("Digite: 5 para emprestar livro");
            System.out.println("Digite: 6 para devolver livro");
            System.out.println("Digite: 0 para sair");
            opção = sc.nextInt();
            sc.nextLine();

            switch (opção) {

                case 1:
                    cadastrarUsuario(sc);
                    break;
                case 2:
                    cadastrarLivro(sc);
                    break;
                case 3:
                    listarUsuario();
                    break;
                case 4:
                    listarLivros();
                    break;
                case 5:
                    emprestarLivro(sc);
                    break;
                case 6:
                    devolverLivro(sc);
                    break;
                case 0:
                    System.out.println("Saindo da biblioteca games123 oficial");
                    break;
            }
        } while (opção != 0);
    }

}
