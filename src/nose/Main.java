/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nose;

/**
 *
 * @author USUARIO
 */
public class Main {

    public static void main(String[] args) {

        // SOBRECARGA
        Operaciones op = new Operaciones();

        System.out.println("Suma 2 números: " + op.sumar(2, 3));
        System.out.println("Suma 3 números: " + op.sumar(2, 3, 4));
        System.out.println("Suma double: " + op.sumar(2.5, 3.5));

        System.out.println("----------------------");

        // ERRORES
        System.out.println("División: " + Calculadora.dividir(10, 0));
        System.out.println("Conversión: " + Calculadora.convertirNumero("abc"));

        System.out.println("----------------------");

        // COLECCIONES
        ListaEstudiantes lista = new ListaEstudiantes();

        lista.agregar("Diogo");
        lista.agregar("Carlos");
        lista.agregar("Maria");

        lista.mostrar();
    }
}
