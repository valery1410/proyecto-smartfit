package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Membreía smartfit🏋️‍♀️🏋️‍♂️");
        System.out.println("-------------------------------");
        //Objetivo: crear un sotfware que permita el ingreso de un usuario con nombre y contraseña
        // solo permita hasta 3 intentos y si no logra ingresar lo bloquee

        // 1.simular los datos de la base de datos
        String nombreGuardadoEnBaseDeDatos="valery";
        String contraseñaGuardadaBD="valery1410";

        // 2.capturando los datos del usuario



        //contador de opciones
        Integer contador=0;
        while (contador<3){

            Scanner leerTeclado= new Scanner(System.in);
            System.out.println("1.digita tu usuario🧍‍♂️🧍:");
            String nombreDigitado=leerTeclado.nextLine();
            System.out.println("2.digita tu contraseña🔒");
            String contraseñaDigitada=leerTeclado.nextLine();

            // 3.comparar si los datos coinsiden o no
            if (nombreGuardadoEnBaseDeDatos.equals(nombreDigitado) && contraseñaGuardadaBD.equals(contraseñaDigitada)){

                System.out.println("Bienvenido");
                break;

            }else {

                System.out.println("No puedes entrar");
                contador++;

            }
        }




    }
}