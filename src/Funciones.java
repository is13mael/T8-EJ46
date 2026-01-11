public class Funciones {
    public static void ImprimirLaM(int altura){
        int ancho = altura * 2;

        for(int i = 0; i < altura; i++){
            for(int j = 0; j < ancho; j++){
                if (j == 0 || j == ancho - 1) {
                    System.out.print("*");
                }
                else if (i < altura - 1 && (j == i + 1 || j == ancho - i - 2)) {
                    System.out.print("*");
                }else if (i == altura - 1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}