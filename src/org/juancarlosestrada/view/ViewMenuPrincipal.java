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
            opcionMenu = Integer.parseInt(leer.nextLine());
        
    }
                     
    
}

public void mostrarMenuMatematica(){
    
    
  }


}