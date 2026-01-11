public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce la altura de la M: ");
        int opcion = Integer.parseInt(System.console().readLine());

        Funciones.ImprimirLaM(opcion);
    }
}
