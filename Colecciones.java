import java.util.HashMap;
import java.util.Scanner;

public class Colecciones {
    public static void main(String[] args) {

        HashMap<String, Double> estudiantes = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Eliminar estudiante");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
           opcion = Integer.parseInt(sc.nextLine());
            

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese nota: ");
                  double nota = Double.parseDouble(sc.nextLine());

                    estudiantes.put(nombre, nota);
                    System.out.println("Estudiante agregado.");
                    break;

                case 2:
                    System.out.println("\nLista de estudiantes:");
                    for (String key : estudiantes.keySet()) {
                        System.out.println(key + " - Nota: " + estudiantes.get(key));
                    }
                    break;

                case 3:
                    System.out.print("Ingrese nombre a buscar: ");
                    String buscar = sc.nextLine();

                    if (estudiantes.containsKey(buscar)) {
                        System.out.println("Nota: " + estudiantes.get(buscar));
                    } else {
                        System.out.println("No encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese nombre a eliminar: ");
                    String eliminar = sc.nextLine();

                    estudiantes.remove(eliminar);
                    System.out.println("Estudiante eliminado.");
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 5);

        sc.close();
    }
    }