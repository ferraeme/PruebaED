package com.arrays;

public class Listas {
    public static void main(String[] args){
        int[] num = {12, 4, 20, 5, 15};
        int suma = 0;
        System.out.println("La suma recorrida en el array es:");
        for (int i : num){ // esto es un for - each
            suma += i;
            System.out.print(suma + " ");
        }
        System.out.println(" ");
        System.out.println("La suma total deirecta es: " + suma);

        System.out.println("Los valores de la lista ( con for-each) son: ");
        for (int i : num){
            System.out.print (i + " ");
        }
        System.out.println(" ");


        System.out.println("Los valores de la lsita (con for normal) es; ");
        for (int i = 0; i < num.length ; i++){
            System.out.print(num[i] + " ");
        }
        System.out.println(" ");

        int mayor = 0;
        System.out.println("El numero mayor de toda la tabla es: ");
        for (int i = 0; i < num.length; i++){
            if(num[i]>num[mayor]){
                mayor = i;
            }
        }
        System.out.println(num[mayor]);


        int menor = 0;
        System.out.println("El numero menor de toda la tabla es; ");
        for (int j = 0; j < num.length; j++){
            if(num[j] < num[menor]){
                menor = j;
            }
        }
        System.out.println(num[menor]);


        int media = 0;
        int sumaM = 0;
        System.out.println("La media de los valores de la tabla es: ");
        for (int k : num){
            sumaM += k;
        }
        media = sumaM / num.length;
        System.out.println(media);



    }
}
