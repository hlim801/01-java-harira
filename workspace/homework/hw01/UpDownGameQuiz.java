package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameQuiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        int answer = (int) (Math.random() * 50) + 1;
        int count = 0;


        while(true){
            System.out.println("1~50 사이 숫자 입력: ");
            int input = scanner.nextInt();

            if (input < 1 || input > 50){
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                continue;
            }
            count ++;

            if (answer > input){
                System.out.println("UP");
            } else if (answer < input){
                System.out.println("DOWN");
            }else {
                System.out.println("정답입니다! " + count + "번 만에 맞혔습니다.");
                break;
            }
        }


    }
}