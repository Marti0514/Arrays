package Program;

// Estudiante: Martina Pasquel
// Matrícula: 290578351
// Fecha: 24-08-05

import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args) {
        //Scanner para lectura de teclado
        Scanner scanner = new Scanner(System.in);

        //Asignación manual para estudiantes
        String[] nombres = new String[4];
        int[] edades = new int[4];
        char[] sexos = new char[4];

        // Llenado manual
        nombres[0] = "Victoria"; edades[0] = 18; sexos[0] = 'F';
        nombres[1] = "Nicolas"; edades[1] = 27; sexos[1] = 'M';
        nombres[2] = "Valentina"; edades[2] = 20; sexos[2] ='F';
        nombres[3] = "Octavio"; edades[3] = 24; sexos[3] = 'M';

        //Mostrar datos de los estudiantes
        System.out.println("=== Datos de estudiantes (asignación manual) ===");
        displayStudents(nombres, edades, sexos);

        // Captura dinámica según cantidad de alumnos indicada
        System.out.print("\n¿Cuántos alumnos deseas capturar? ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer tras nextInt

        //Crear nuevos arreglos con tamaño definido por user
        String[] dynNombres = new String[cantidad];
        int[] dynEdades = new int[cantidad];
        char[] dynSexos = new char[cantidad];

        //Llenar los arreglos mediante teclado
        fillStudents(scanner, dynNombres, dynEdades, dynSexos);

        //Mostrar los datos capturados dinámicamente
        System.out.println("\n=== Datos de estudiantes (captura dinámica) ===");
        displayStudents(dynNombres, dynEdades, dynSexos);
        //Cerrar scanner
        scanner.close();
    }
    // Muestra en pantalla los datos de los estudiantes
    public static void displayStudents(String[] names,int[] ages, char[] genders) {
        System.out.printf("%-10s %-5s %-5s%n", "Nombre", "Edad", "Sexo");
        System.out.println("----------------------------");
        for (int i = 0; i < names.length; i++) {
            System.out.printf("%-10s %-5d %-5c%n", names[i], ages[i],genders[i]);
        }
    }
    //Captura los datos de estudiantes desde teclado usando ciclo for
    public static void fillStudents(Scanner sc, String[] names, int[] ages, char[] genders) {
        for (int i = 0; i < names.length; i++) {
            System.out.printf("Alumno %d:%n", i + 1);
            System.out.print(" Nombre: ");
            names[i] = sc.nextLine();
            System.out.print(" Edad: ");
            ages[i] = sc.nextInt();
            sc.nextLine(); //Limpiar buffer tras nextInt

            System.out.print(" Sexo (M/F): ");
            genders[i] = sc.nextLine().toUpperCase().charAt(0);

            System.out.println(); //Línea en blanco para separar entradas
        }
    }
}
