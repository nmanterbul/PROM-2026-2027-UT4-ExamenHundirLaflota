package edu.masanz.da.ut4.model;

import edu.masanz.da.ut4.Utils.Utils;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;

import static edu.masanz.da.ut4.Utils.Utils.*;

public class Tablero {

   private int anchura;
   private int altura;
   private String nombreJugador;
   private Barco barco1, barco2, barco3;


    public Tablero(int anchura, int altura, String nombreJugador) {
        this.anchura = anchura;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocar(Barco barco){

        if (Utils.ALTURA_TABLERO<= barco.getFila() && 0 > barco.getFila() && Utils.ANCHURA_TABLERO <= barco.getColumna() && 0> barco.getColumna()){
            return true;
        }
        return false;
    }

    public boolean hayColision(Barco barco1, Barco barco2){

        if (barco1.getFila() == barco2.getFila() || barco1.getColumna() == barco2.getColumna()){
            return true;
        }
        return false;

    }


    public boolean colocarBarco(Barco barco){

        if (sePuedeColocar(barco)){

            if (barco1 == null){
                this.barco1 = barco;
            } else if (barco2 == null) {
                this.barco2 = barco;
            }else if (barco3 == null){
                this.barco3 = barco;
            }else {
                System.out.println("No se pueden colocar mas barcos");
            }

            if (barco1 !=null){
                if (!hayColision(barco1,barco)){
                    return true;
                }
            }

            if (barco2 !=null){
                if (!hayColision(barco2, barco)){
                    return true;
                }
            }

            if (barco3!=null){
                if (!hayColision(barco3, barco)){
                    return true;
                }
            }
        }

        return false;
    }


    public void mostrarTablero(){

        for (int i = 0; i <Utils.ALTURA_TABLERO ; i++) {
            for (int j = 0; j < Utils.ANCHURA_TABLERO; j++) {
               if (barco1.estaEn(i,j)){
                   System.out.print("1"+ barco1.getColor());
               } else if (barco2.estaEn(i,j)) {
                   System.out.print("2" + barco2.getColor());
               } else if (barco3.estaEn(i,j)) {
                   System.out.print("3" + barco3.getColor());

               }else {
                   System.out.print(Utils.CIAN);
               }
            }
            System.out.println();
        }

    }


    public void generarTablero(){

        while(barco1 == null || barco2 == null || barco3 == null){
            Scanner teclado = new Scanner(System.in);
            System.out.println("Introduce informacion del barco. De manera automatica o aleatoria");
            String opcion = teclado.nextLine().toLowerCase();

            if (opcion.equals("automatico")){

                if (barco1 == null){
                    Barco barco = new Barco();
                    barco1 = barco;
                } else if (barco2 == null) {
                    Barco barco = new Barco();
                    barco2 = barco;
                } else if (barco3 == null) {
                    Barco barco = new Barco();
                    barco3 = barco;
                }
            } else if (opcion.equals("manual")) {
                System.out.println("Indica en que fila quieres colocar el barco.");
                int  fila = Integer.parseInt(teclado.nextLine());

                System.out.println("Indica en que columna quieres colocar el barco.");
                int  columna = Integer.parseInt(teclado.nextLine());

                System.out.println("Indica si el barco esta en vertical, si lo esta, pon true si no false.");
                boolean esVertical = teclado.nextBoolean();

                System.out.println("Indica la longitud del barco.");
                int longitud = Integer.parseInt(teclado.next());

                System.out.println("Indica el color del barco");
                String color = teclado.nextLine().toLowerCase();

                if (color.equals(ROJO)){
                    Barco barco = new Barco(fila, columna, esVertical,longitud, ROJO);



                    if (!colocarBarco(barco)){
                        System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                    }else {
                      colocarBarco(barco);
                    }

                } else if (color.equals(Utils.VERDE)) {
                    Barco barco = new Barco(fila, columna, esVertical,longitud, Utils.VERDE);



                    if (!colocarBarco(barco)){
                        System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                    }else {
                        colocarBarco(barco);
                    }



                } else if (color.equals(Utils.AMARILLO)) {
                    Barco barco = new Barco(fila, columna, esVertical,longitud, Utils.AMARILLO);

                    if (!colocarBarco(barco)){
                        System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                    }else{
                        colocarBarco(barco);
                    }
                } else if (color.equals(Utils.AZUL)) {
                    Barco barco = new Barco(fila, columna, esVertical,longitud, Utils.AZUL);

                    if (!colocarBarco(barco)){
                        System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                    }else {
                        colocarBarco(barco);
                    }
                }else if (color.equals(MAGENTA)){
                    Barco barco = new Barco(fila, columna, esVertical,longitud, MAGENTA);

                    if (!colocarBarco(barco)){
                        System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                    }else {
                        colocarBarco(barco);
                    }
                }else {
                    System.out.println("El color indicado es incorrecto. Introdudce uno de estos colores: ROJO,VERDE,AMARILLO,AZUL,MAGENTA.");

                    String colores = teclado.nextLine().toLowerCase();

                    if (colores.equals(ROJO)){
                        Barco barco = new Barco(fila, columna, esVertical,longitud, ROJO);
                        if (!colocarBarco(barco)){
                            System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                        }else {
                            colocarBarco(barco);
                        }

                    } else if (colores.equals(Utils.VERDE)) {
                        Barco barco = new Barco(fila, columna, esVertical,longitud, Utils.VERDE);

                        if (!colocarBarco(barco)){
                            System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                        }else {
                            colocarBarco(barco);
                        }
                    } else if (colores.equals(Utils.AMARILLO)) {
                        Barco barco = new Barco(fila, columna, esVertical,longitud, Utils.AMARILLO);

                        if (!colocarBarco(barco)){
                            System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                        }else {
                            colocarBarco(barco);
                        }
                    } else if (colores.equals(Utils.AZUL)) {
                        Barco barco = new Barco(fila, columna, esVertical,longitud, Utils.AZUL);

                        if (!colocarBarco(barco)){
                            System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                        }else {
                            colocarBarco(barco);
                        }
                    }else if (colores.equals(MAGENTA)){
                        Barco barco = new Barco(fila, columna, esVertical,longitud, MAGENTA);
                        if (!colocarBarco(barco)){
                            System.out.println("Ha habido un error, no se puede colocar el barco. Intentalo de nuevo.");
                        }else {
                            colocarBarco(barco);
                        }
                    }
                }



            }else {
                System.out.println("No se ha seleccionado un modo correcto.");
            }
        }

    }

    public boolean haPerdido(){
        if (barco1.getVidas() <0 && barco2.getVidas() <0 && barco3.getVidas() < 0){
            return true;
        }

        return false;
    }

    public void recibirDisparo(int fila, int col){

        if (barco1.estaEn(fila,col)){
            barco1.hundido();
        } else if (barco2.estaEn(fila,col)) {
            barco2.hundido();
        } else if (barco3.estaEn(fila,col)) {
            barco3.hundido();
        }
    }
}
