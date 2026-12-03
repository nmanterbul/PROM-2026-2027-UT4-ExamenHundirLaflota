package edu.masanz.da.ut4.model;

import edu.masanz.da.ut4.Utils.Utils;

import java.util.Random;

import static edu.masanz.da.ut4.Utils.Utils.*;

public class Barco {

   private int fila;
   private int columna;
   private boolean esVertical;
   private int longitud;
   private int vidas;
   private String color;



    public Barco(int fila, int columna, boolean esVertical, int longitud, String color) {

        this.fila = fila;
        this.columna = columna;
        this.esVertical = esVertical;
        this.color = color;
        this.vidas = VIDAS_BARCO;

        if (longitud < LONG_MIN_BARCO){
            this.longitud = LONG_MIN_BARCO;
        }

        if (longitud > LONG_MAX_BARCO){
            this.longitud = LONG_MAX_BARCO;
        }


    }

    public Barco() {
        Random generador = new Random();
        this.fila = generador.nextInt(0, ALTURA_TABLERO);
        this.columna = generador.nextInt(0,ANCHURA_TABLERO);

        if (generador.nextInt(0,2) == 0){
            this.esVertical = true;
        }else {
            this.esVertical = false;
        }

        this.longitud = generador.nextInt(LONG_MIN_BARCO,LONG_MAX_BARCO+1);
        this.vidas = VIDAS_BARCO;

        int generadorColor = generador.nextInt(0,5);


        switch (generadorColor){

            case 0:
                this.color = ROJO;
                break;

            case 1:
                this.color = VERDE;
                break;

            case 2:
                this.color = AMARILLO;
                break;

            case 3:
                this.color = AZUL;
                break;

            case 4:
                this.color = MAGENTA;
                break;


        }


        // CON IFS
//        if (generadorColor == 0){
//            this.color = ROJO;
//        }else if (generadorColor == 1){
//            this.color = VERDE;
//        } else if (generadorColor == 2) {
//            this.color = AMARILLO;
//        } else if (generadorColor == 3) {
//            this.color = AZUL;
//        }else if (generadorColor == 4){
//            this.color = MAGENTA;
//
//        } else if (generadorColor == 4) {
//            this.color = CIAN;
//        }
    }

    public boolean estaEn(int fila, int col){

        if (esVertical && col == columna && fila == this.fila){
            return true;
        }else if (!esVertical && col == columna && fila == this.fila){
            return true;
        }
        return false;
    }


    public void tocado(int numBarco, String nombreJugador){

        if (vidas >0){
            vidas--;
            System.out.println("EL barco"+numBarco+ " del jugador/a "+nombreJugador+ " ha sido tocado");
        }
        hundido();
    }


    public void hundido(){
        System.out.println("El barco ha sido hundido");
    }


    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public boolean isEsVertical() {
        return esVertical;
    }

    public void setEsVertical(boolean esVertical) {
        this.esVertical = esVertical;
    }

    public int getLongitud() {
        return longitud;
    }

    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return this.color + "Barco{" +
                "fila:" + fila +
                ", columna:" + columna +
                ", esVertical:" + esVertical +
                ", longitud:" + longitud +
                ", vidas:" + vidas +
                '}' + RESET;
    }
}
