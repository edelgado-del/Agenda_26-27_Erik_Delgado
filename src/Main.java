import java.sql.SQLOutput;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);


        int[] ids = new int[100];
        String[] nombres = new String[100];
        int totalContactos = 0;
        int siguienteId = 1;

        while (true){
            System.out.println("1. Crear nuevo contacto");
            System.out.println("2. Buscar contacto existente");
            System.out.println("3. Editar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            int opcion = sc.nextInt();
            switch(opcion){
                case 1:
                    System.out.println("Has elejido crear contacto");

                    System.out.println("Introduce el nombre: ");
                    sc.nextLine();
                    String nombre = sc.nextLine();

                    ids[totalContactos] = siguienteId;
                    nombres[totalContactos] = nombre;

                    System.out.println("Contacto guardado -> ID: " + siguienteId + " | Nombre: " + nombre);

                    totalContactos++;
                    siguienteId++;
                    break;
                case 2:
                    System.out.println("Has elejido buscar contacto");
                    System.out.print("Introduce el ID a buscar: ");
                    int idBuscar = sc.nextInt();
                    sc.nextLine();
                    boolean encontrado = false;

                    for (int i = 0; i < totalContactos; i++) {
                        if (ids[i] == idBuscar) {
                            System.out.println("ID: " + ids[i] + " | Nombre: " + nombres[i]);
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("No existe ningún contacto con ese ID.");
                    }
                    break;
                case 3:
                    System.out.println("Has elejido editar contacto");
                    break;
                case 4:
                    System.out.println("Has elejido eliminar conntacto");
                    break;
                case 5:
                    System.out.println("Has elejido salir");
                    break;
            }
            if (opcion == 5){
                break;
            }
        }
    }
}