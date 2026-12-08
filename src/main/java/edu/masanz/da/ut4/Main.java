package edu.masanz.da.ut4;

import edu.masanz.da.ut4.Utils.Utils;
import edu.masanz.da.ut4.model.Barco;
import edu.masanz.da.ut4.model.Tablero;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Tablero tablero1 = new Tablero(Utils.ANCHURA_TABLERO, Utils.ALTURA_TABLERO,"Nahia");
        Tablero tablero2 = new Tablero(Utils.ANCHURA_TABLERO, Utils.ALTURA_TABLERO,"Nerea");

        tablero1.generarTablero();
        tablero2.generarTablero();


        tablero1.mostrarTablero();

        tablero2.mostrarTablero();

        int num = (int) (Math.random()*2)+1;
        Scanner teclado = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;

        if (num == 1){
            System.out.println("Introduce la fila  para dispararle a un barco:");
            int fila = Integer.parseInt(teclado.nextLine());
            System.out.println("Introduce la col  para dispararle a un barco:");
            int col = Integer.parseInt(teclado.nextLine());
            tablero1.recibirDisparo(fila,col);
        }else {
            System.out.println("Introduce la fila  para dispararle a un barco:");
            int fila = Integer.parseInt(teclado.nextLine());
            System.out.println("Introduce la col  para dispararle a un barco:");
            int col = Integer.parseInt(teclado.nextLine());
            tablero2.recibirDisparo(fila,col);


        }

        while (!tablero1.haPerdido() && !tablero2.haPerdido()){
            System.out.println("Introduce la fila  para dispararle a un barco:");
            int fila = Integer.parseInt(teclado.nextLine());
            System.out.println("Introduce la col  para dispararle a un barco:");
            int col = Integer.parseInt(teclado.nextLine());

            tablero1.recibirDisparo(fila,col);
            num1++;

            System.out.println("Introduce la fila  para dispararle a un barco:");
             fila = Integer.parseInt(teclado.nextLine());
            System.out.println("Introduce la col  para dispararle a un barco:");
             col = Integer.parseInt(teclado.nextLine());
            tablero2.recibirDisparo(fila,col);
            num2++;

        }

        if (tablero2.haPerdido()){
            System.out.println("Ha ganado el jugador 1. Cantidad total de turnos: "+num1);
        }else {
            System.out.println("Ha ganado el jugador 2.Cantidad total de turnos: "+num2);
        }



    }
}