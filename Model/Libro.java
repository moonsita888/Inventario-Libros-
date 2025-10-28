package model;

public class Libro {
    private String id;
    private String nombre;
    private String genero;
    private String autor;
    private int anioPublicacion;
    private String editorial;
    private int numeroPaginas;

    public Libro(String id, String nombre, String genero, String autor, int anioPublicacion, String editorial, int numeroPaginas) {
        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.editorial = editorial;
        this.numeroPaginas = numeroPaginas;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getGenero() { return genero; }
    public String getAutor() { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }
    public String getEditorial() { return editorial; }
    public int getNumeroPaginas() { return numeroPaginas; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setAnioPublicacion(int anioPublicacion) { this.anioPublicacion = anioPublicacion; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public void setNumeroPaginas(int numeroPaginas) { this.numeroPaginas = numeroPaginas; }

    @Override
    public String toString() {
        return id + "," + nombre + "," + genero + "," + autor + "," + anioPublicacion + "," + editorial + "," + numeroPaginas;
    }

    public static Libro fromString(String linea) {
        String[] datos = linea.split(",");
        if (datos.length == 7) {
            try {
                return new Libro(
                        datos[0],
                        datos[1],
                        datos[2],
                        datos[3],
                        Integer.parseInt(datos[4]),
                        datos[5],
                        Integer.parseInt(datos[6])
                );
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
}