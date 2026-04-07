import java.util.Scanner;

public class AdvancedCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcion;
        boolean activo = true;

        do {
            mostrarMenu();
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    suma(scanner);
                }
                case 2 -> {
                    resta(scanner);
                }
                case 3 -> {
                    multiplicar(scanner);
                }
                case 4 -> {
                    dividir(scanner);
                }
                case 5 -> {
                    potencia(scanner);
                }
                case 6 -> {
                    raizCuadrada(scanner);
                }
                case 7 -> {
                    modulo(scanner);
                }
                case 8 -> {
                    salir(scanner);
                    activo = false;
                }

                default -> System.out.println("Opción inválida");
            }

            if (activo) {
                System.out.println("Presiona ENTER para continuar...");
                scanner.nextLine();
                scanner.nextLine();
            }

        } while (activo);

        scanner.close();
    }

    //====================
    //MENU
    //====================
    public static void mostrarMenu() {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();

        System.out.println("\n=== CALCULADORA ===");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Potencia");
        System.out.println("6. Raíz cuadrada");
        System.out.println("7. Módulo o residuo");
        System.out.println("8. Salir");
        System.out.print("Elige una opción: ");
    }

    //====================
    //fUNCIONES 
    //====================
    public static void suma(Scanner scanner) {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();
        System.out.println("\n=== Sumar ===");
        int a = leerNumero(scanner, "Insertar primer dígito: ");
        int b = leerNumero(scanner, "Insertar segundo dígito: ");
        int resultado = sumar(a, b);
        System.out.println("----------------------");
        System.out.println("Resultado: " + resultado);
    }
    
    public static void resta(Scanner scanner) {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();
        System.out.println("\n=== Restar ===");
        int a = leerNumero(scanner, "Insertar primer dígito: ");
        int b = leerNumero(scanner, "Insertar segundo dígito: ");
        int resultado = restar(a, b);
        System.out.println("----------------------");
        System.out.println("Resultado: " + resultado);
    }

    public static void multiplicar(Scanner scanner) {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();                    
        System.out.println("\n=== Multiplicar ===");
        int a = leerNumero(scanner, "Insertar primer dígito: ");
        int b = leerNumero(scanner, "Insertar segundo dígito: ");
        int resultado = multiplicar(a, b);
        System.out.println("----------------------");
        System.out.println("Resultado: " + resultado);
    }

    public static void dividir(Scanner scanner) {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();                    
        System.out.println("\n=== Dividir ===");
        int a = leerNumero(scanner, "Insertar primer dígito: ");
        int b = leerNumero(scanner, "Insertar segundo dígito: ");
        double resultado = dividir(a, b);
        System.out.println("----------------------");
        System.out.println("Resultado: " + resultado);
    }

    public static void potencia(Scanner scanner) {    
        System.out.print("\033[H\033[2J"); 
        System.out.flush();                    
        System.out.println("\n=== Potencia ===");
        int a = leerNumero(scanner, "Insertar base: ");
        int b = leerNumero(scanner, "Insertar exponente: ");
        int resultado = potencia(a, b);
        System.out.println("----------------------");
        System.out.println("Resultado: " + resultado);
    }

    public static void raizCuadrada(Scanner scanner) {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();                    
        System.out.println("\n=== Raíz Cuadrada ===");
        int a = leerNumero(scanner, "Insertar número: ");
        double resultado = raizCuadrada(a);
        System.out.println("----------------------");
        System.out.println("Resultado: " + resultado);
    }

    public static void modulo(Scanner scanner) {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();                    
        System.out.println("\n=== Módulo o residuo ===");
        int a = leerNumero(scanner, "Insertar primer dígito: ");
        int b = leerNumero(scanner, "Insertar segundo dígito: ");
        int resultado = modulo(a, b);
        System.out.println("----------------------");
        System.out.println("Resultado: " + resultado);
    }

    public static void salir(Scanner scanner) {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();                    
        System.out.println("Saliendo...");
    }

    //====================
    //VARIABLES A Y B 
    //====================
    public static int leerNumero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextInt();
    }


    //====================
    //CALCULOS Y RESTRICCIONES
    //====================
    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int restar(int a, int b) {
        return a - b;
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    public static double dividir(int a, int b) {
        if (b == 0) {
            System.out.println("Error: no se puede dividir por cero");
            return 0;
        }
        return (double) a / b;
    }

    public static int potencia(int a, int b) {
        return (int) Math.pow(a, b);
    }

    public static double raizCuadrada(int a) {
        if (a < 0) {
            System.out.println("Error: no se puede calcular raíz cuadrada de un número negativo");
            return 0;
        }
        return Math.sqrt(a);
    }

    public static int modulo(int a, int b) {
        if (b == 0) {
            System.out.println("Error: no se puede calcular módulo con divisor cero");
            return 0;
        }
        return a % b;
    }
}