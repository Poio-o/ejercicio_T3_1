public class App {
    public static void main(String[] args) throws Exception {

        int num1 = 0;
        int num2 = 0;
        System.out.print("""
                Este programa multiplica dos números enteros.
                Por favor, introduzca el primer número:  """);
        num1 = Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca el segundo número: ");
        num2 = Integer.parseInt(System.console().readLine());
        System.out.printf("%d * %d = %d", num1, num2, num1 * num2);
    }
}
