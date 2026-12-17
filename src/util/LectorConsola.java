package util;
import java.time.LocalDate;
import java.util.Scanner;

public class LectorConsola {
        public static String pedirTexto (Scanner teclado, String mensaje){
        System.out.println(mensaje);
        String cadena = teclado.nextLine();
        return cadena;
    }

    public static double pedirDecimal (Scanner teclado, String mensaje, double min, double max){
        double valor=0;
        boolean valido;
        //mientras el dato introducido por el usuario no sea válido seguimos pidiendo el dato
        do {
            valido = false;
            System.out.println(mensaje);
            // con metodo hasNexInt() comprobamos que sea un valor decimal. Mas adelante usaremos excepciones.
            if (teclado.hasNextDouble()){ //si escribio un nº decimal
                valor = teclado.nextDouble(); //limpiamos el salto de linea que deja nextDouble
                teclado.nextLine(); //limpiamos el retorno de carro
                if (valor >=min && valor<=max){
                    valido = true;
                }else{
                    System.out.println("El nº debe estar comprendido entre " + min + " y " + max);
                }
            }else{ //escribio un valor que no era nº decimal
                teclado.nextLine(); //destaca lo que usuario escribiera
                System.out.println("Escriba un número entero valido comprendido entre " + min + " y " + max);
            }
            
        } while (!valido);
        return valor;
    }
    


    //----------------
    public static int pedirEntero (Scanner teclado, String mensaje, int min, int max){
        int valor=0;
        boolean valido;
        //mientras el dato introducido por el usuario no sea válido seguimos pidiendo el dato
        do {
            valido= true;
            System.out.println(mensaje);
            // con metodo hasNexInt() comprobamos que sea un valor entero. Mas adelante usaremos excepciones.
            if (teclado.hasNextInt()){ //si escribio un nº entero
                valor = teclado.nextInt();
                teclado.nextLine(); //limpiamos el salto de linea que deja nextInt
                if (valor >=min && valor<=max){
                    valido = true; //el nº escrito es correcto Cambio valor de la bandera
                }else{
                    System.out.println("El nº debe estar comprendido entre " + min + " y " + max);
                }
            }else{ //escribio un valor que no era nº entero
                teclado.nextLine(); //destaca lo que usuario escribiera
                System.out.println("Escriba un número entero valido comprendido entre " + min + " y " + max);
            }
            
        } while (!valido);
        return valor;
    }

    //----------------
    //---- Programaremos un pedirFecha sencillo, mas adelante veremos ejercicios con las fechas

    public static LocalDate pedirFecha (Scanner teclado, String mensaje){
        System.out.println(mensaje);
        int anio = pedirEntero (teclado, "Año: ", 1900, LocalDate.now().getYear());
        int mes = pedirEntero(teclado, "Mes:", 1, 12);
        int dia = pedirEntero(teclado, "Dia", 1, 31);
        return LocalDate.of (anio, mes, dia); //devolvemos objeto fecha
    }
}
