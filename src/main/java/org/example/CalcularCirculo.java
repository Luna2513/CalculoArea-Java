package org.example;

public class CalcularCirculo {
    private float area, perimetro;

    public float hallarArea(float radio){

        area=(float) Math.PI *radio *radio;
        return area;
    }//fin metodo hallarArea

    public float hallarPerimetro(float radio){
        perimetro=(float) Math.PI * 2 * radio;
        return perimetro;
    }//fin metodo hallarPerimetro

}

