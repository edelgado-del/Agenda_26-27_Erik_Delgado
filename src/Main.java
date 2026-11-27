import java.sql.SQLOutput;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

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
                    break;
                case 2:
                    System.out.println("Has elejido buscar contacto");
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