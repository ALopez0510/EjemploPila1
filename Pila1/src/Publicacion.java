
public class Publicacion {
    private int codigo;
    private String titulo;
    private String mensaje;

    public Publicacion(int codigo, String titulos, String mensaje) {
        this.codigo = codigo;
        this.titulo = titulos;
        this.mensaje = mensaje;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "Publicación " +
                "codigo: " + codigo +
                ", título: " + titulo +
                ", mensaje: " + mensaje + '\n';
    }
}
