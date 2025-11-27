/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package exa2_25550474;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class EXA2_25550474 {

    /**
     * @param args the command line arguments
     */
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int valor = 0;
        System.out.println("Introduce un valor: ");
        System.out.println("¿Quiere imprimir numeros primos o no primos?");
        int opcion = 0;
            if(opcion == 1){
             for (int i = 2 ; i = valor; i++) {
            if (opcion == 2){
                for (int i = 2; i < valor; i++){
                int residuo = valor % i;
                if (residuo == 0){
                    for(int j = 1; j <= valor; j++){
                        System.out.print("*");
                    }
                    System.out.println("");
                }
            }
            }
            }if (opcion != 3){ 
            } else {
                System.out.println("Saliendo del sistema....");
            }
        }while(opcion != 3);
        for (int i = 1; i <= valor; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
        System.out.println();
     }
        for (int k = valor; k >= 1; k--) {
            for (int j = 1; j <= k; j++) {
                System.out.print("*");
            }
        System.out.println();
    }
    
    }
}
