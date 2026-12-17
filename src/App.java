import java.util.Random;
import java.util.Scanner;
import util.Colores;
import util.LectorConsola;

public class App {
    public static void main(String[] args) throws InterruptedException {

        Scanner teclado = new Scanner(System.in);

        String nombreUsuario;
        int opcion;

        Random random = new Random();

        String[] pilotos = {
            "Fernando Alonso", "Carlos Sainz",
            "Max Verstappen", "Lewis Hamilton",
            "Lando Norris", "George Russell"
        };

        String[] neumaticos = {
            "Blando", "Medio", "Duro"
        };

        // Ajustes de rendimiento, desgaste por vuelta y penalizacion
        double[] ventajaNeumatico = {-2.0, -1.0, 0.0};
        double[] degradacionPorVuelta = {10.0, 5.0, 1.0};
        final double PENALIZACION = 0.06;

        // Datos de carrera para cada piloto
        double[] tiempos = new double[pilotos.length];
        double[] desgaste = new double[pilotos.length];
        int[] neumaticoPiloto = new int[pilotos.length];

        nombreUsuario = LectorConsola.pedirTexto(teclado, "¿Cual es tu nombre? ");

        System.out.println(Colores.VERDE + "Bienvenido al Juego: " + Colores.CIAN + nombreUsuario + " A CORRER" + Colores.RESET);

        // Bucle principal del menu hasta que el usuario elija salir
        do {
            mostrarMenu();
            opcion = LectorConsola.pedirEntero(teclado, "Elige una opcion: ", 1, 3);
            ejecutarOpcion(opcion, teclado, pilotos, neumaticos, ventajaNeumatico, degradacionPorVuelta, PENALIZACION, tiempos, desgaste, neumaticoPiloto, random);
        } while (opcion != 3);

        System.out.println(Colores.ROJO + "Gracias " + Colores.AMARILLO + "por " + Colores.ROJO + "jugar." + Colores.RESET);
        teclado.close();
    }

    // Menu principal del juego
    public static void mostrarMenu() {
        System.out.println("\n=== JUEGO DE CARRERAS ===");
        System.out.println("1. Nueva Carrera");
        System.out.println("2. Proximos circuitos");
        System.out.println("3. Salir");
    }

    // Dirige al usuario segun la opcion elegida en el menu
    public static void ejecutarOpcion(int opcion, Scanner teclado, String[] pilotos, String[] neumaticos, double[] ventajaNeumatico, double[] degradacionPorVuelta, final double PENALIZACION, double[] tiempos, double[] desgaste, int[] neumaticoPiloto, Random random) throws InterruptedException {
        if (opcion == 1) {
            nuevaCarrera(teclado, pilotos, neumaticos, ventajaNeumatico, degradacionPorVuelta, PENALIZACION, tiempos, desgaste, neumaticoPiloto, random);
        } else if (opcion == 2) {
            mostrarProximosCircuitos();
        }
    }

    // Flujo completo de una carrera: eleccion, preparacion, simulacion y resultados
    public static void nuevaCarrera(Scanner teclado, String[] pilotos, String[] neumaticos, double[] ventajaNeumatico, double[] degradacionPorVuelta, final double PENALIZACION, double[] tiempos, double[] desgaste, int[] neumaticoPiloto, Random random) throws InterruptedException {
        int pilotoElegido = elegirPiloto(teclado, pilotos);
        int neumaticoElegido = elegirNeumatico(teclado, neumaticos);
        int vueltasElegidas = elegirVueltas(teclado);

        prepararCarrera(pilotos, neumaticos, tiempos, desgaste, neumaticoPiloto, pilotoElegido, neumaticoElegido, random);

        simularCarrera(vueltasElegidas, pilotos, neumaticos, neumaticoPiloto, ventajaNeumatico, degradacionPorVuelta, PENALIZACION, tiempos, desgaste, pilotoElegido, random);

        mostrarResultados(pilotos, neumaticos, neumaticoPiloto, tiempos, pilotoElegido);
    }

    // Menu para elegir piloto
    public static int elegirPiloto(Scanner teclado, String[] pilotos) {
        System.out.println("\n--- PILOTOS ---");

        for (int i = 0; i < pilotos.length; i++) {
            System.out.println((i + 1) + ". " + pilotos[i]);
        }

        return LectorConsola.pedirEntero(teclado, "Elige tu piloto: ", 1, pilotos.length);
    }

    // Menu para elegir el tipo de neumatico
    public static int elegirNeumatico(Scanner teclado, String[] neumaticos) {
        System.out.println("\n--- NEUMATICOS ---");

        for (int i = 0; i < neumaticos.length; i++) {
            System.out.println((i + 1) + ". " + neumaticos[i]);
        }

        return LectorConsola.pedirEntero(teclado, "Elige tus neumaticos: ", 1, neumaticos.length);
    }

    // Menu para elegir el numero de vueltas
    public static int elegirVueltas(Scanner teclado) {
        System.out.println("\n--- VUELTAS ---");

        return LectorConsola.pedirEntero(teclado, "Elige el numero de vueltas (5-10): ", 5, 10);
    }

    // Reinicia tiempos y desgaste, y asigna neumaticos aleatorios a los rivales
    public static void prepararCarrera(String[] pilotos, String[] neumaticos, double[] tiempos, double[] desgaste, int[] neumaticoPiloto, int pilotoElegido, int neumaticoElegido, Random random) {
        for (int i = 0; i < pilotos.length; i++) {
            tiempos[i] = 0;
            desgaste[i] = 0;
            neumaticoPiloto[i] = random.nextInt(neumaticos.length);
        }
        neumaticoPiloto[pilotoElegido - 1] = neumaticoElegido - 1; // Se resta 1 porque los arrays empiezan en 0
    }

    public static void simularCarrera(int vueltasElegidas, String[] pilotos, String[] neumaticos, int[] neumaticoPiloto, double[] ventajaNeumatico, double[] degradacionPorVuelta, final double PENALIZACION, double[] tiempos, double[] desgaste, int pilotoElegido, Random random) throws InterruptedException {
        System.out.println(Colores.AMARILLO + "\n¡COMIENZA LA CARRERA!" + Colores.RESET);

        // Carrera vuelta a vuelta
        for (int v = 1; v <= vueltasElegidas; v++) {

            for (int i = 0; i < pilotos.length; i++) {
                int n = neumaticoPiloto[i];

                // Tiempo base aleatorio ajustado por el neumatico y el desgaste acumulado
                double tiempoVuelta = 80 + random.nextDouble() * 10;
                tiempoVuelta += ventajaNeumatico[n];
                tiempoVuelta += desgaste[i] * PENALIZACION;

                tiempos[i] += tiempoVuelta;

                desgaste[i] += degradacionPorVuelta[n];
                if (desgaste[i] > 100) {
                    desgaste[i] = 100; // Limita el desgaste maximo al 100%
                }
            }

            int lider = obtenerLider(pilotos, tiempos);

            int mio = pilotoElegido - 1;
            System.out.printf("Vuelta %d/%d | Lider: %s | " + Colores.CIAN + "%s" + Colores.RESET
                    + " (%s)%n",
                    v, vueltasElegidas, pilotos[lider], pilotos[mio],
                    neumaticos[neumaticoPiloto[mio]]);

            Thread.sleep(700); //Hace que el programa se detenga durante 700 milisegundos
        }
    }

    // Busca el indice del piloto con menor tiempo acumulado
    public static int obtenerLider(String[] pilotos, double[] tiempos) {
        int lider = 0;
        for (int i = 1; i < pilotos.length; i++) {
            if (tiempos[i] < tiempos[lider]) {
                lider = i;
            }
        }
        return lider;
    }

    // Busca el indice del ganador al terminar la carrera
    public static int obtenerGanador(double[] tiempos) {
        int ganador = 0;
        for (int i = 1; i < tiempos.length; i++) {
            if (tiempos[i] < tiempos[ganador]) {
                ganador = i;
            }
        }
        return ganador;
    }

    // Muestra la tabla final con los tiempos y señala al piloto del usuario
    public static void mostrarResultados(String[] pilotos, String[] neumaticos, int[] neumaticoPiloto, double[] tiempos, int pilotoElegido) {
        int ganador = obtenerGanador(tiempos);

        System.out.println(Colores.VERDE + "\n--- RESULTADOS ---" + Colores.RESET);
        System.out.printf("%-18s %-9s %s%n", "Piloto", "Neumatico", "Tiempo total");

        for (int i = 0; i < pilotos.length; i++) {
            String marca = (i == pilotoElegido - 1) ? "  <- TU" : "";
            System.out.printf("%-18s %-9s %.2f s%s%n",
                    pilotos[i],
                    neumaticos[neumaticoPiloto[i]],
                    tiempos[i],
                    marca);
        }

        System.out.println("\nGanador: " + pilotos[ganador]);
    }

    // Seccion del menu para futuros circuitos
    public static void mostrarProximosCircuitos() {
        System.out.println(Colores.AMARILLO + "\n--- PROXIMOS CIRCUITOS ---" + Colores.RESET);
        System.out.println("¡Proximamente!");
    }
}
