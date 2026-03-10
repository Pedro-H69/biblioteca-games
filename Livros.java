public class Livros {
    String titulo;
    String usuarioid;
    boolean emprestar;

    public Livros(String titulo) {
        this.titulo = titulo;
        this.emprestar = false;
        this.usuarioid = null;
    }
}
