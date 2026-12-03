

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String[] names = {"홍길동", "김철수", "이영희", "박민수", "최지우"};
        int[] scores;

        scores = readData(names);

        printStudentScores(names, scores);

        double avg = calculateAverage(scores);
        System.out.printf("전체 평균 점수: %.2f\n", avg);

        int maxIdx = getMaxScoreIndex(scores);

        System.out.println("최고 점수: " + scores[maxIdx]
                + " (" + names[maxIdx] + ")");
    }

    // 점수 입력 메서드
    public static int[] readData(String[] names) {

        Scanner keyboard = new Scanner(System.in);
        int[] scores = new int[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + " 점수 입력: ");
            scores[i] = keyboard.nextInt();
        }

        return scores;
    }

    // 학생 점수 출력 메서드
    public static void printStudentScores(String[] names, int[] scores) {

        System.out.println("\n학생별 점수");

        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + " : " + scores[i] + "점");
        }
    }

    // 평균 계산 메서드
    public static double calculateAverage(int[] scores) {

        int sum = 0;

        for (int i = 0; i < scores.length; i++) {
            sum = sum + scores[i];
        }

        return (double) sum / scores.length;
    }

    // 최고 점수 인덱스 찾기
    public static int getMaxScoreIndex(int[] scores) {

        int maxIdx = 0;

        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > scores[maxIdx]) {
                maxIdx = i;
            }
        }

        return maxIdx;
    }
}
