
package org.juancarlosestrada.main;
import org.juancarlosestrada.controller.ControllerLogica;
import org.juancarlosestrada.view.ViewMenuPrincipal;

/**
 *
 * @author Juan Carlos Estrada
 */
public class Main {

    public static void main(String[] args) {
        ViewMenuPrincipal menu = new ViewMenuPrincipal();
        ControllerLogica logica = new ControllerLogica();
        System.out.println("es mayor de edad? "+logica.verificadorEdad(18));
        System.out.println("es numero par? "+logica.verificadorNumeroPar(4));
        System.out.println("el numero esta en el rango? "+logica.validaRango(3, 4, 10));
        System.out.println("Login " +logica.loginSimple("admin", "1234"));
        System.out.println("anio Bisiesto " +logica.anioBisiesto(2024));
        System.out.println("El numero mayor es: "+logica.numeroMayor(0, 10));
        
        System.out.println("Mi primer programa");
        //menu.mostrarMenu();
                
    }
    
}
