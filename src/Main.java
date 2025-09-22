import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.lang.Math;

/**
 * Початок роботи програми.
 * <p>
 * Зчитує межу з консолі, генерує числа Фібоначчі, виводить повні квадрати.
 * </p>
 */
public class Main {
    /**
     * Основний метод програми.
     *
     * @param args не використовується.
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть до якого числа будуть рахувати числа Фібоначчі (включно): ");
        long numFromUser = sc.nextLong();

        long num1 = 0, num2 = 1, sum = 0;
        List<FullSquare> list = new ArrayList<>();

        for (int i = 1; i < numFromUser; i++) {
            if (i == 1) {
                FullSquare temp = new FullSquare(i, sum);
                list.add(temp);
                continue;
            }
            sum = num1 + num2;
            num1 = num2;
            num2 = sum;
            System.out.println(sum);
            if (Math.sqrt(sum) % 1 == 0) {
                FullSquare temp = new FullSquare(i, sum);
                list.add(temp);
            }
        }

        if (list.isEmpty()) {
            System.out.println("Немає повних квадратів");
        } else {
            System.out.println("Повні квадрати:");
            for (FullSquare obj : list) {
                System.out.println(obj.getSequenceNumber() + " " + obj.getValue());
            }
        }
        sc.close();
    }
}