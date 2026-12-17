package util;

import java.time.LocalDate;
import java.util.Scanner;

public class LectorConsola {

    public static String pedirTexto(Scanner teclado, String mensaje) {
        String cadena;
        boolean valido;
        do {
            valido = false;
            System.out.println(mensaje);
            cadena = teclado.nextLine().trim();
            if (!cadena.isEmpty()) {
                valido = true;
            } else {
                System.out.println("El texto no puede estar vacío.");
            }
        } while (!valido);
        return cadena;
    }

    public static double pedirDecimal(Scanner teclado, String mensaje, double min, double max) {
        double valor = 0;
        boolean valido;
        // Mientras el dato introducido por el usuario no sea válido seguimos pidiéndolo
        do {
            valido = false;
            System.out.println(mensaje);
            // Con hasNextDouble() comprobamos que sea un valor decimal sin usar try-catch
            if (teclado.hasNextDouble()) {
                valor = teclado.nextDouble();
                teclado.nextLine(); // Limpiamos el salto de línea que deja nextDouble()
                if (valor >= min && valor <= max) {
                    valido = true;
                } else {
                    System.out.println("El nº debe estar comprendido entre " + min + " y " + max);
                }
            } else {
                teclado.nextLine(); // Descartamos lo que escribió el usuario
                System.out.println("Escriba un número decimal válido comprendido entre " + min + " y " + max);
            }
        } while (!valido);
        return valor;
    }

    public static int pedirEntero(Scanner teclado, String mensaje, int min, int max) {
        int valor = 0;
        boolean valido;
        // Mientras el dato introducido por el usuario no sea válido seguimos pidiéndolo
        do {
            valido = false;
            System.out.println(mensaje);
            // Con hasNextInt() comprobamos que sea un valor entero sin usar try-catch
            if (teclado.hasNextInt()) {
                valor = teclado.nextInt();
                teclado.nextLine(); // Limpiamos el salto de línea que deja nextInt()
                if (valor >= min && valor <= max) {
                    valido = true;
                } else {
                    System.out.println("El nº debe estar comprendido entre " + min + " y " + max);
                }
            } else {
                teclado.nextLine(); // Descartamos lo que escribió el usuario
                System.out.println("Escriba un número entero válido comprendido entre " + min + " y " + max);
            }
        } while (!valido);
        return valor;
    }

    public static boolean pedirSiNo(Scanner teclado, String mensaje) {
        boolean resultado = false;
        boolean valido;
        do {
            valido = false;
            System.out.println(mensaje + " (s/n): ");
            String respuesta = teclado.nextLine().trim().toLowerCase();
            if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí")) {
                resultado = true;
                valido = true;
            } else if (respuesta.equals("n") || respuesta.equals("no")) {
                resultado = false;
                valido = true;
            } else {
                System.out.println("Respuesta no válida. Escriba 's' (sí) o 'n' (no).");
            }
        } while (!valido);
        return resultado;
    }

    public static LocalDate pedirFecha(Scanner teclado, String mensaje) {
        System.out.println(mensaje);
        int anio = pedirEntero(teclado, "Año: ", 1900, LocalDate.now().getYear());
        int mes = pedirEntero(teclado, "Mes: ", 1, 12);
        int maxDias = LocalDate.of(anio, mes, 1).lengthOfMonth();
        int dia = pedirEntero(teclado, "Día: ", 1, maxDias);
        return LocalDate.of(anio, mes, dia);
    }
}