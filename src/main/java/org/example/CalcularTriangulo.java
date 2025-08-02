package org.example;

public class CalcularTriangulo {
    private float areaTriang, perimetroTriang;

    public float getAreaTriang (float base, float altura) {

        areaTriang= (base * altura)/2;

        return areaTriang;
    }

    public float getPerimetroTriang (float Lado1, float Lado2, float Lado3){

        perimetroTriang= Lado1+Lado2+Lado3;

        return perimetroTriang;
    }
}
