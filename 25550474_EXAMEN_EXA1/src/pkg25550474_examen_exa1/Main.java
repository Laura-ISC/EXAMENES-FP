/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pkg25550474_examen_exa1;
import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Main {

   
   final static String PIN = "1234"; 
    public static void main(String[] args) {       
  
     Scanner captu = new Scanner(System.in);
     String pin;
     
     System.out.println("    BIENVENIDO   ");
       System.out.println("BANCO X");
       System.out.print("Pin: ");
       pin = captu.nextLine();
           if (pin.equals(PIN)){
            System.out.println("ACCESO CORRECTO");
            
          }else{ //usuario incorrecto
          System.out.println("ACCESO DENEGADO");
          }

    }
    
}
