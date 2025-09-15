/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cursosonline;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CursoDeManejo cdm = new CursoDeManejo("presencial", 1, true);
        CursoDeCocina cdc = new CursoDeCocina("onLine", 3, false);
        
        Usuario usuario = new Usuario("Jorge", 34);

        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("Elegí un curso:");
            System.out.println("1. Curso de manejo");
            System.out.println("2. Curso de cocina");
            System.out.println("3. Mostrar info usuario");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            int opcionUtensilio = sc.nextInt();

            switch (opcionUtensilio) {
                case 1:
                    menuCursos(cdm, sc);
                    break;
                case 2:
                    menuCursos(cdc, sc);
                    break;
                case 3:
                    usuario.mostrarInformacion();
                    break;
                case 4:
                    salir = true;
                    System.out.println("¡Hasta la próxima!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }

    public static void menuCursos(Curso curso, Scanner sc) {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENÚ DE " + curso.getClass().getSimpleName() + " ===");
            System.out.println("1. Mostrar información");
            System.out.println("2. Registrarse");
            System.out.println("3. Volver al menú principal");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    curso.mostrarInformacion();
                    break;
                case 2:
                    if (curso.estaEnCurso()) {  
                        System.out.println("Usted se ha inscripto con exito.");
                        
                    } else {
                        System.out.println("Curso no disponible actualmente.");
                    }
                    break;
                case 3:
                    salir = true;
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
