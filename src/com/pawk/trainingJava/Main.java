package com.pawk.trainingJava;


import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {

        int length = 180;
        int width = 120;
        int surface = length * width;

        double perimeter = (length + width) * 2;
        int difference = length - width;
        double ratio = (width / length );

        System.out.println("la différence entre la longueur et la largeur est de " +difference);
        System.out.println("la surface est de " + surface);
        System.out.println("le périmètre est de " + perimeter);
        System.out.println("le ratio est de " + ratio);

        



    }
}