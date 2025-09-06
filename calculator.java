import java.util.ArrayList;
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> historial = new ArrayList<>();

        System.out.println("=== Calculadora v2 ===");
        boolean run = true;
        while (run) {
            System.out.println("\n--- Menú ---");
            System.out.println("1) Sumar");
            System.out.println("2) Restar");
            System.out.println("3) Ver historial");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            int op = sc.nextInt();

            if (op == 0) { 
                run = false; 
                break; 
            }

            if (op == 3) {
                if (historial.isEmpty()) {
                    System.out.println("Historial vacío.");
                } else {
                    System.out.println("=== Historial ===");
                    for (String h : historial) {
                        System.out.println(h);
                    }
                }
                continue;
            }

            System.out.print("a: "); 
            double a = sc.nextDouble();
            System.out.print("b: "); 
            double b = sc.nextDouble();

            if (op == 1) {
                double res = a + b;
                System.out.println("Resultado: " + res);
                historial.add(a + " + " + b + " = " + res);
            } else if (op == 2) {
                double res = a - b;
                System.out.println("Resultado: " + res);
                historial.add(a + " - " + b + " = " + res);
            } else {
                System.out.println("Opción inválida");
            }
        }
        sc.close();
        System.out.println("Saliendo de la calculadora...");
    }
}


