/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nose;

/**
 *
 * @author USUARIO
 */
import java.util.ArrayList;

public class ListaEstudiantes {

    private ArrayList<String> estudiantes = new ArrayList<>();

    public void agregar(String nombre) {
        estudiantes.add(nombre);
    }

    public void mostrar() {
        System.out.println("Lista de estudiantes:");
        for (String e : estudiantes) {
            System.out.println("- " + e);
        }
    }
}