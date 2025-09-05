public class calculator {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("===Calculadora UTP 2025===");
        boolean run = true;
        while(run) {
            System.out.println("1) Suma");
            System.out.println("2) Resta");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            int op = sc.nextInt();
            
            if(op == 0) {
                run = false;
                break;
            }
            System.out.print("a: ");
            double a = sc.nextDouble();
            System.out.print("b: " );
            double b = sc.nextDouble();

            if (op == 1) {
                System.out.println("Resultado: " + (a + b));
            }else if (op == 2) {
                System.out.println("Resultado: " + (a - b));
            }else {
                System.out.println("Opción inválida");
            }
        }
        sc.close();
    }
}
