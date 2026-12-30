package ch08;

public class ForQuiz {
    public static void main(String[] args) {

        // add 1~100
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println(sum);

        // adds only the odd numbers 1~100
        int oddSum = 0;
        for (int i = 1; i <= 100; i += 2) {
            oddSum += i;
        }
        System.out.println(oddSum);

        // adds even numbers 1~100
        int evenSum = 0;
        for (int i = 2; i <= 100; i += 2) {
            evenSum += i;
        }
        System.out.println(evenSum);
    }
}