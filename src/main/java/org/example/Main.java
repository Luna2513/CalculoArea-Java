package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Instanciar clases
        Scanner scanner=new Scanner(System.in);
        CalcularCirculo circulo=new CalcularCirculo();
        CalcularCuadrado cuadrado=new CalcularCuadrado();
        CalcularTriangulo triangulo=new CalcularTriangulo();

        //Definir variables

        float area,perimetro,radio,lado,base,altura,Lado1,Lado2,Lado3;
        byte   opcion;

        //Menu de acciones

        do {
            System.out.println("Areas y Perimetros");
            System.out.println("1.Circulo");
            System.out.println("2.Cuadrado");
            System.out.println("3.Triangulo");
            System.out.println("4.Salir");
            System.out.println("Seleccione entre 1 y 4");
            opcion=scanner.nextByte();
            {

                switch (opcion){
                    case 1:
                        System.out.println("Escribir el radio del circulo");
                        radio=scanner.nextFloat();
                        area=circulo.hallarArea(radio);
                        perimetro=circulo.hallarPerimetro(radio);

                        System.out.println("El area de el circulo es: "+area);
                        System.out.println("El perimetro de el circulo es: "+perimetro);
                        break;

                    case 2:
                        System.out.println("Escribir la distancia de un lado del cuadrado");
                        lado=scanner.nextFloat();
                        area=cuadrado.hallarAreaCuadrado(lado);
                        perimetro=cuadrado.getPerimetroCuadrado(lado);

                        System.out.println("El area de el cuadrado es: "+area);
                        System.out.println("El perimetro de el cuadrado es: "+perimetro);
                        break;

                    case 3:
                        System.out.println("Escribir la base de el triangulo");
                        base=scanner.nextFloat();
                        System.out.println("Escribir la altura de el triangulo");
                        altura=scanner.nextFloat();
                        System.out.println("Escribir el tamaño de el Lado #1 de el triangulo");
                        Lado1=scanner.nextFloat();
                        System.out.println("Escribir el tamaño de el Lado #2 de el triangulo");
                        Lado2=scanner.nextFloat();
                        System.out.println("Escribir el tamaño de el Lado #3 de el triangulo");
                        Lado3=scanner.nextFloat();

                        area=triangulo.getAreaTriang(base,altura);
                        perimetro=triangulo.getPerimetroTriang(Lado1,Lado2,Lado3);

                        System.out.println("El area de el triangulo es: "+area);
                        System.out.println("El perimetro de el triangulo es: "+perimetro);
                        break;
                }
            }//fin del selector
        }while (opcion !=4);{


        }

    }
}