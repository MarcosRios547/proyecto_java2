public class NaveEspacial_Main {
    public static void main(String[] args) {
        NaveEspacial_Principal nave = new NaveEspacial_Principal("Apolo", 50);

        nave.mostrarEstado();
        nave.avanzar(10);       
        nave.recargarCombustible(40);
        nave.despegar();
        nave.avanzar(15);
        nave.mostrarEstado();
    }
}
