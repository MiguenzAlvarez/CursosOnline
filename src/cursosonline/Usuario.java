/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cursosonline;

/**
 *
 * @author Luly_
 */
public class Usuario{
    //atributo
    private String nombre;
    private int edad;
    
    //constructor
    public Usuario(String nombre, int edad){ 
        this.nombre = nombre;
        this.edad = edad;
    }
    
    //método
    private boolean inscripto = false;

    public void registrarse(){
        if (edad < 18) {
            System.out.println("No puede cursar si es menor.");
        } else {
            this.inscripto = true;
        }
    }
    
/*    public void ingresarNombre(String nombre){
        System.out.println("Ingrese su nombre: ");
    }
    
    public void ingresarEdad(int edad){
        System.out.println("Ingrese su edad: ");
    }
    
    public boolean getInscripcion(){
        return inscripto;
    }*/
    
    public void mostrarInformacion(){
        System.out.println("Usted es " + this.nombre + ".");
        System.out.println("Usted tiene " + this.edad + ".");
        System.out.println("¿Usted está cursando?: " + (inscripto ? "Sí" : "No"));
    }
}
