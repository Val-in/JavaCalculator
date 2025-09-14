import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;
        double result = 0.0;
        boolean hasResult = false;

        while (isRunning) {

            double operand1;
            double operand2;

            if (!hasResult) {
                while (true) {
                    System.out.print("Введите первое число: ");
                    if (scanner.hasNextDouble()) {
                        operand1 = scanner.nextDouble();
                        break;
                    } else {
                        System.out.println("Ошибка! Это не число. Попробуйте снова.");
                        scanner.next();
                    }
                }
                result = operand1;
                hasResult = true;
            }

            System.out.print("Введите операцию (+; -; *; /; C - сброс; S - выход): ");
            String input = scanner.next().toLowerCase();
            char operation = input.charAt(0);

            if (operation == 's') {
                System.out.println("Калькулятор выключается...");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Калькулятор выключен.");
                isRunning = false;
                continue;
            }

            if (operation == 'c' || operation == 'с') { //проверяем ввод с разных раскладок.
                result = 0;
                hasResult = false;
                System.out.println("Результат сброшен.");
                continue;
            } else if (operation != '+' && operation != '-' && operation != '*' && operation != '/') {
                System.out.println("Неизвестная операция! Попробуйте снова.");
                continue;
            }

            while (true) {
                System.out.print("Введите второе число: ");
                if (scanner.hasNextDouble()) {
                    operand2 = scanner.nextDouble();
                    break;
                } else {
                    System.out.println("Ошибка! Это не число. Попробуйте снова.");
                    scanner.next();
                }
            }

            switch (operation) {
                case '+':
                    result = Calculations.sum(result, operand2);
                    break;
                case '-':
                    result = Calculations.deduct(result, operand2);
                    break;
                case '*':
                    result = Calculations.multiply(result, operand2);
                    break;
                case '/':
                    if (operand2 == 0) {
                        System.out.println("Ошибка: деление на ноль!");
                    } else {
                        result = Calculations.divide(result, operand2);
                    }
                    break;
            }
        }
    }
}


