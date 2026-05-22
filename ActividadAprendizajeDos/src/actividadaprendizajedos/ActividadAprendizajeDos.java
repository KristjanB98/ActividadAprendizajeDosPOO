/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadaprendizajedos;
import java.util.Scanner;
/**
 *
 * @author krist
 */
public class ActividadAprendizajeDos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Persona[] personas = new Persona[5];
        guardarPersonas(personas, teclado);
        mostrarNombreGenero(personas);
        
        System.out.println("\nPromedio edades: " + promedioEdades(personas));
        System.out.println("Cantidad Masculinos: " + contarMasculinos(personas));
        System.out.println("Cantidad Femeninos: " + contarFemeninos(personas));
        
        teclado.close();
    }
    
    // guardar personas 
    public static void guardarPersonas(Persona[] personas, Scanner teclado) {
        for (int i = 0; i < personas.length; i++){
            System.out.println("\nPersona: " + (i + 1));
            
            System.out.println("Nombre: ");
            String nombre = teclado.nextLine();
            
            System.out.println("Apellido: ");
            String apellido = teclado.nextLine();
            
            System.out.println("Genero (Masculino / Femenino): ");
            String genero = teclado.nextLine();
            
            System.out.println("Edad: ");
            int edad = teclado.nextInt();
            
            teclado.nextLine();
            
            personas[i] = new Persona(nombre, apellido, genero, edad);
            
        }
    }
    
    // nombre y genero 
    public static void mostrarNombreGenero(Persona[] personas){
        System.out.println("\n******* Nombres Y Generos *******");
        
        for (Persona persona : personas) {
            System.out.println(persona.mostrarDatos());
        }
    }
    // Promedio
    public static double promedioEdades(Persona[] personas){
        int suma = 0;
        
        for (Persona persona : personas){
            suma += persona.getEdad();
        }
        return (double) suma / personas.length;
    }
    //Masculinos 
    public static int contarMasculinos(Persona[] personas){
        int contador = 0;
        
        for (Persona persona : personas){
            
            if(persona.getGenero().equalsIgnoreCase("Masculino")){
                contador++;
            }
        }
        return contador;
    }
    //Femeninos 
    
    public static int contarFemeninos(Persona[] personas){
        int contador = 0;
        
        for (Persona persona : personas){
            if(persona.getGenero().equalsIgnoreCase("Femenino")){
                contador++;
            }
            
        }
        return contador;
    }
}
