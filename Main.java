import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập vào một số nguyên dương: ");

        try {
            if (!scanner.hasNextInt()) {
                String invalidInput = scanner.next();
                throw new InputMismatchException("Lỗi: '" + invalidInput + "' không phải là một số nguyên hợp lệ!");
            }

            int number = scanner.nextInt();

            if (number <= 0) {
                System.out.println("Lỗi: Số nhập vào phải lớn hơn 0. Các số ≤ 0 không hợp lệ để kiểm tra số nguyên tố.");
            } else {
                if (xacThuc.isPrime(number)) {
                    System.out.println("Kết quả: " + number + " LÀ số nguyên tố.");
                } else {
                    System.out.println("Kết quả: " + number + " KHÔNG PHẢI là số nguyên tố.");
                }
            }

        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}