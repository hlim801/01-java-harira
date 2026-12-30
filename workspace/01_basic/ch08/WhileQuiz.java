package ch08;

import java.sql.SQLOutput;

public class WhileQuiz {
    public static void main(String[] args){
        System.out.println("===[문제1] while 문으로 1~10 합계 구하기 ===");
        int i = 1;
        int sum =0;

        while (i<=10){
            sum += i;
            i++;
        }

        System.out.println("1부터 10까지의 합: " + sum);
    }
}
