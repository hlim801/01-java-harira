package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidQuiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        int height;

        do {
            System.out.print("피라미드 층수 입력 (1~10): ");
            height = scanner.nextInt();

            if (height < 1 || height > 10) {
                System.out.println("1~10 사이의 숫자를 입력해 주세요.");
            }

        } while (height < 1 || height > 10);

        for (int i = 1; i <= height; i++) {
            for (int j = 0; j < height - i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        scanner.close();
    }
}