/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.juancarlosestrada.view;
import  java.util.Scanner;

/**
 *
 * @author informatica
 */
public class ViewMenuPrincipal {
    int opcionMenu = 0;
    Scanner leer = new Scanner(System.in); 
    
    
    public void mostrarMenu() {
        
        while (opcionMenu == 0){
            System.out.println("Bienvenido, Seleccione una opcion: ");
            System.out.println("1. Operaciones Matematicas");
            System.out.println("2. Operaciones de Texto");
            System.out.println("3. Operaciones de Logica");
            System.out.println("4. Salir de el Sistema");
            opcionMenu = Integer.parseInt(leer.nextLine());
        
    }
                     
    
}

public void mostrarMenuMatematica(){
    
    
  }


}