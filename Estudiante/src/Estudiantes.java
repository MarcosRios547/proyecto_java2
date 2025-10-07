public class Estudiantes {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Juan", "Perez", "Programacion II", 8.0);

        e1.mostrarInfo();
        e1.subirCalificacion(1.0);
        e1.bajarCalificacion(0.5);
        e1.mostrarInfo();
    }
}
