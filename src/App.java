public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca el primer número: ");
        double num1 = Double.parseDouble(System.console().readLine());
        System.out.print("Por favor, introduzca el segundo número: ");
        double num2 = Double.parseDouble(System.console().readLine());
        System.out.printf("""
                x = %.1f
                y = %.1f
                x + y = %.1f        
                x - y = %.1f   
                x / y = %f   
                x * y = %.1f   
                """, num1, num2, num1+num2, num1-num2, (double)num1/num2, num1*num2);
    }
}
