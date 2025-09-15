/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cursosonline;

/**
 *
 * @author Luly_
 */
public class Curso {
    //atributos
    private String formato;
    private int duracion;
    public boolean enCurso;
    
    //constructor
    public Curso(String n, int d){
        this.formato = n;
        this.duracion = d;
    }
    
    //métodos
    public void mostrarInformacion(){
        System.out.println("Este curso es formato " + formato + ".");
        System.out.println("Duración: " + duracion + " mes.");
    }

    public boolean estaEnCurso(){
        return enCurso;
    }
}
