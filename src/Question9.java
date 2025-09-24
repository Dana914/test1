import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("첫 번째 숫자: ");
        double num1 = scanner.nextDouble();


        System.out.print("연산자(+, -, *, /): ");
        String operator = scanner.next();


        System.out.print("두 번째 숫자: ");
        double num2 = scanner.nextDouble();

        double result;


        if (operator.equals("+")) {
            result = num1 + num2;
            System.out.printf("결과: %.2f\n", result);
        } else if (operator.equals("-")) {
            result = num1 - num2;
            System.out.printf("결과: %.2f\n", result);
        } else if (operator.equals("*")) {
            result = num1 * num2;
            System.out.printf("결과: %.2f\n", result);
        } else if (operator.equals("/")) {

            if (num2 == 0) {
                System.out.println("0으로 나눌 수 없습니다.");
            } else {
                result = num1 / num2;
                System.out.printf("결과: %.2f\n", result);
            }
        } else {
            System.out.println("잘못된 연산자입니다.");
        }


        scanner.close();
    }
}
