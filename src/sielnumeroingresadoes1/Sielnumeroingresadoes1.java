/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sielnumeroingresadoes1;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Sielnumeroingresadoes1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        int opcion;

        System.out.print("Ingrese un número (1 o 2): ");
        opcion = sc.nextInt();

        if (opcion == 1) {
            sc.nextLine(); // Limpiar buffer
            System.out.print("Ingrese un nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese la edad: ");
            int edad = sc.nextInt();

            System.out.println("\nNombre: " + nombre);
            System.out.println("Edad: " + edad);

        } else if (opcion == 2) {
            System.out.print("Ingrese el valor del producto: ");
            double valor = sc.nextDouble();

            double descuento = valor * 0.30;
            double precioFinal = valor - descuento;

            System.out.println("\nEl valor con 30% de descuento es: " + precioFinal);
        } else {
            System.out.println("Opción no válida.");
        }
    }
    
}
