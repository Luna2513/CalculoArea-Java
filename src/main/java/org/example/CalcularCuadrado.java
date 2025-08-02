package org.example;

public class CalcularCuadrado {
    private float  areaCuadrado, perimetroCuadrado;

    public float hallarAreaCuadrado(float Lado){

        areaCuadrado= Lado * Lado;

        return areaCuadrado;
    }//Fin metodo hallarAreaCuadrado


    public float getPerimetroCuadrado(float Lado) {

        perimetroCuadrado= Lado*4;

        return perimetroCuadrado;
    }
}
