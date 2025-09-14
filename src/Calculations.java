public class Calculations {
    public static double sum(double a, double b) {
        double result = a + b;
        System.out.print("Результат сложения: ");
        System.out.println(a + b);
        return result;
    }

    public static double deduct(double a, double b) {
        double result = a - b;
        System.out.print("Результат вычитания: ");
        System.out.println(a - b);
        return result;
    }

    public static double multiply(double a, double b) {
        double result = a * b;
        System.out.print("Результат умножения: ");
        System.out.println(a * b);
        return result;
    }

    public static double divide(double a, double b) {
        double result = a / b;
        System.out.print("Результат деления: ");
        System.out.println(a / b);
        return result;
    }
}
