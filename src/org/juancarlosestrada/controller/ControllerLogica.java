/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.juancarlosestrada.controller;

/**
 *
 * @author informatica
 */
public class ControllerLogica {
    
    public boolean verificadorEdad(int edad){
        if(edad >= 18){
            return true;
        }else{
            return false;
        }
    }
    
    public boolean verificadorNumeroPar(int numero){
        if (numero % 2   == 0){
            return true;
        }else{
            return false;
        }
    }
    
    public String semaforo(String color){
        if(color.equals("verde")){
            return "Avanzar";
        }else if(color.equals("amarillo")){
            return "Precaución";
        }else{
            return "Detenerse";
        }
    }
    
    public boolean validaRango(int numero, int min, int max){
        if(numero >= min && numero <= max){
            return true;
        }else{
            return false;
        }
    }
    
    public boolean loginSimple(String usuario, String contrasenia){
      if(usuario.equals ("admin")&& contrasenia.equals("1234")){
        return true;
      }else{
        return false;
      }
    }
    
    
    public boolean anioBisiesto(int anio ){
        if((anio %4 == 0 && anio %100 != 0)||(anio %400 == 0 )){
            return true;
        }else{
            return false;
        }
       
    }
    public int numeroMayor(int num1, int num2){
        if(num1 > num2){
          return num1;
        }else{
            return num2;
        }
  
    }
  
    public boolean validarNota(int nota){
        if(nota >= 60){
            return true;
        }else{
            return false;
        }
        
    }
    
    public boolean validaTriangulo(int lado1, int lado2, int lado3){
        if ((lado1 + lado2 > lado3) && 
        (lado1 + lado3 > lado2) && 
        (lado2 + lado3 > lado1)) {
            return true;
        }else{
            return false;
        }
    
    }
    
   public boolean validaCadena(String cadena1,String cadena2){
       if(cadena1.equals(cadena2)){
           return true;
       }else{
           return false;
       }
   
   }
    
}
