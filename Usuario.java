public class Usuario {
    String nome;
    String id;

    private static int contador = 1;

    public Usuario(String nome) {
        this.nome = nome;
        this.id = String.format("%03d", contador);
        contador++;
    }
}
