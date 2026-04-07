package com.Introduccion;
import java.util.Scanner;

public class Listas1 {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numI;
        int[] num = new int[10];
        for (int i = 0; i < num.length; i++){
            System.out.println("Introduce "+ (10 - i) +" numeros:");
            numI = sc.nextInt();
            num[i] = numI;//!
        }
        for (int i : num){
            System.out.print(i + " ");
        }



    }
}
