import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên N: ");
        int n = Integer.parseInt(scanner.nextLine());

        if (n <= 0)
            System.out.println("Số nhập vào không hợp lệ");
        else {
            int sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.printf("Tổng các số từ 1 -> %d là: %d", n, sum);
        }
    }
}