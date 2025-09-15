/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cursosonline;

/**
 *
 * @author Luly_
 */
public class CursoDeManejo extends Curso{
    
    //constructor
    public CursoDeManejo(String formato, int duracion, boolean enCurso){
        super(formato, duracion);
    }
    
    //método sobre escrito
    @Override
    public void mostrarInformacion(){
        System.out.println("Este curso no requiere experiencia.");
    } 
    
}
