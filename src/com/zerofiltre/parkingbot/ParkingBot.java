package com.zerofiltre.parkingbot;


public class ParkingBot {

    /*
    * Ceci est la fonction principale d'un programme java
    * @param args représente les données pass
    * */
    public static void main(String[] args) {
        sayHello(args[0]);
    }

      private static void sayHello(String arg){
            String welcomeMessage = "Hello " + args[0] + ", bienvenue au Parking Zerofiltre";
            System.out.println(welcomeMessage);
            String services = "Nous offrons les services suivant: Gardinage, laverie, ...";
            String warning = "Depechez-vous d'entrer car il n'y aura bientot plus de place";

            System.out.println(services);
            System.out.println(warning.toUpperCase());
      }

}