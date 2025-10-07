public class Libros {
    public static void main(String[] args) {
        Libro libro1 = new Libro("El Quijote", "Cervantes", 1605);

        libro1.mostrarInfo();

        libro1.setAnioPublicacion(3000);

        libro1.setAnioPublicacion(2005);

        libro1.mostrarInfo();
    }
}
