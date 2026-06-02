 
import java.util.Random;
import java.util.Scanner;

public class RollDices {

   
    static final int VIDAS_INICIALES = 5; 
    
    static final int CARA_MAX = 6;
    static final int CARA_MIN = 1;

    
    static int totalLanzamientos = 0;
    static int totalPares = 0;
    static int totalImpares = 0;
    static int totalIguales = 0;

  
    static Random random = new Random();

  
    static int[] lanzarDados() {
        int dado1 = random.nextInt(CARA_MAX) + CARA_MIN;
        int dado2 = random.nextInt(CARA_MAX) + CARA_MIN;
        return new int[]{dado1, dado2};
    }

   
    static void mostrarInforme() {
        System.out.println("\n========== INFORME FINAL ==========");
        System.out.println("Total de lanzamientos : " + totalLanzamientos);
        System.out.println("Tiros con suma par    : " + totalPares);
        System.out.println("Tiros con suma impar  : " + totalImpares);
        System.out.println("Tiros con dados iguales: " + totalIguales);
        System.out.println("===================================");
    }

   
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int vidas = VIDAS_INICIALES;

        
        int ultimoValorIgual = -1;   
        int contadorConsecutivos = 0; 

        System.out.println("====== ROLL DICES ======");
        System.out.println("Vidas iniciales: " + vidas);
        System.out.println("========================\n");

        while (true) {
            System.out.print("Presione ENTER para lanzar los dados (o escriba 'salir' para terminar)...");
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("salir")) {
                System.out.println("\nJuego terminado por el jugador.");
                break;
            }

            
            int[] dados = lanzarDados();
            int dado1 = dados[0];
            int dado2 = dados[1];
            int suma = dado1 + dado2;

            totalLanzamientos++;
            System.out.println("--- L" + totalLanzamientos + " ---");
            System.out.println("Dado 1: " + dado1 + "  |  Dado 2: " + dado2 + "  |  Suma: " + suma);

            
            if (dado1 == dado2) {
                totalIguales++;

                if (dado1 == ultimoValorIgual) {
                    contadorConsecutivos++;
                } else {
                   
                    ultimoValorIgual = dado1;
                    contadorConsecutivos = 1;
                }

                
                if (dado1 == 6) {
                    vidas++;
                    System.out.println(">> ¡Par de SEISES! Ganas una vida extra. Vidas: " + vidas);
                }

                
                if (contadorConsecutivos >= 3) {
                    System.out.println("\n*** YOU WIN *** ¡3 lanzamientos consecutivos con dados iguales!");
                    mostrarInforme();
                    scanner.close();
                    return;
                }

            } else {
                
                ultimoValorIgual = -1;
                contadorConsecutivos = 0;
            }

            
            if (suma % 2 == 0) {
                totalPares++;
                System.out.println(">> Suma par. El juego continúa.");
            } else {
                totalImpares++;
                vidas--;
                System.out.println(">> Suma impar. Pierdes una vida. Vidas restantes: " + vidas);

                if (vidas <= 0) {
                    System.out.println("\n*** GAME OVER *** ¡Te quedaste sin vidas!");
                    mostrarInforme();
                    scanner.close();
                    return;
                }
            }

            System.out.println("Vidas actuales: " + vidas + "\n");
        }

        mostrarInforme();
        scanner.close();
    }
}