package com.EjercicioArray;


import java.util.Scanner;

public class Ejercicio {
    Scanner sc = new Scanner(System.in);
    private int[] num = new int[10];
    int contador = 0;

    public void mostrarMenu(){
        int opcion;
        do{
            System.out.println("MENU");
            System.out.println("1. Introducir numeros");
            System.out.println("2. Mostrar valores");
            System.out.println("3. Suma de valores");
            System.out.println("4. Media valores");
            System.out.println("5. Cuales son pares o impares");
            System.out.println("6. Cuales son pares o impares");
            System.out.println("6. Salir");
            System.out.println("Elige una opcion:");

            opcion = sc.nextInt();

            switch (opcion){
                case 1 -> introducirNum();
                case 2 -> mostrarValores();
                case 3 -> sumaValores();
                case 4 -> mediaValores();
                case 5 -> parImpar();
                case 6 -> mostrarInv();
                case 7 -> System.out.println("Hasta pronto");
            }
        } while (opcion != 7);

    }
    public void introducirNum(){
        System.out.println("Introduce un numero: ");
        int numI = sc.nextInt();
        num[contador] = numI;
        contador++;
    }

    public void mostrarValores() {
        if (contador == 0) {
            System.out.println("No hay valores introducidos.");
        } else {
            for (int i  = 0; i < contador; i++){
                System.out.println(num[i]);
            }
        }
    }

    public void mostrarInv(){
        if (contador == 0) {
            System.out.println("No hay valores introducidos.");
        } else {
            for (int i  = contador - 1; i >= 0 ; i--){
                System.out.println(num[i]);
            }
        }
    }

    public int sumaValores(){
        int suma = 0;
        if (contador == 0) {//Validacion
            System.out.println("No hay valores introducidos.");
        } else {
            for (int i  = 0; i < contador; i++){
                suma += num[i];
            }
        }
        System.out.println("La suma de todos los valores introducidor es: " + suma);
        return suma;
    }

    public void mediaValores() {
        int suma = sumaValores();
        if (suma != 0) {//Validacion
            int media = suma / contador;
            System.out.println(media);
        }
    }

    public void mayorNum(){
        int mayor = Integer.MIN_VALUE; // numero mas pequeño  posible
        for (int i : num){ // en for each  por cada cada vuelta se almacena el num del array en i, bucle for nomarl si []
            if (i > mayor){
                mayor = i;
            }
        }
        System.out.println("El valor minimo de la tabla es: " + mayor);
    }

    public void menorNum(){
        int menor = Integer.MAX_VALUE;
        for(int i : num){
            if (i < menor){
                menor = i;
            }
            System.out.println("El valor minumo de la tabla es: " + menor);
        }
    }
    public void parImpar(){
        int contPar = 0;
        int contImp = 0;

        for (int i : num){
            if (i != 0 ) {
                if (i % 2 == 0) {
                    contPar = i;
                } else {
                    contImp = i;
                }
            }
        }
        System.out.println("Pares: " + contPar);
        System.out.println("Imares: " + contImp);
    }

}
