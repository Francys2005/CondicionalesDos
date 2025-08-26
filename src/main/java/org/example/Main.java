package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado= new Scanner(System.in);
        Integer opcionJugador;
        String nombreJugador;
        String cuidad;
        Integer edad;
        String purpura="\u001B[35m";

        System.out.println(purpura+"***Bienvenido al juego de la orca***");

        System.out.println("Cual es tu nombre: ");
        nombreJugador=leerTeclado.nextLine();

        System.out.println("Donde vives: ");
        cuidad=leerTeclado.nextLine();

        System.out.println("Cual es tu edad: ");
        edad=leerTeclado.nextInt();

        //Rutina para validar si el jugador es mayor de 15 años
        //Si es menor no puede jugar

        if (edad>= 15){
            System.out.println("Bienvenido vamos a jugar");
            System.out.printf("Preparate: ");
            System.out.printf("Digita tu opcion de juego: ");
            opcionJugador=leerTeclado.nextInt();
            System.out.printf("Elegiste: "+opcionJugador);
            if (opcionJugador==1){
                System.out.printf("Tu elccion es PIEDRA 🗿");
            }
            else if (opcionJugador==2) {
                System.out.printf("Tu eleccion es PAPEL 🧻");
            }
            else if (opcionJugador==3) {
                System.out.printf("Tu eleccion es TIJERA ✂");
            }
            else {
                System.out.printf("Eleccion INVALIDA ❌");
            }

        }else{
            System.out.println("Eres muy pequeño aun no puedes jugar");
        }





    }
}