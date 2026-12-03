
void main(String[] args) {

    int[] data = {1, 7, 8, 2, 3, 4, 5, 6, 9};

    int[][] result = separate(data);

    printArray("원본 배열", data);
    printArray("짝수 배열", result[0]);
    printArray("홀수 배열", result[1]);
}

// 짝수와 홀수 분리
int[][] separate(int[] data) {

    int evenCount = 0;
    int oddCount = 0;

    for (int i = 0; i < data.length; i++) {
        if (data[i] % 2 == 0) {
            evenCount++;
        } else {
            oddCount++;
        }
    }

    int[][] result = new int[2][];

    result[0] = new int[evenCount];
    result[1] = new int[oddCount];

    int evenIndex = 0;
    int oddIndex = 0;

    for (int i = 0; i < data.length; i++) {
        if (data[i] % 2 == 0) {
            result[0][evenIndex] = data[i];
            evenIndex++;
        } else {
            result[1][oddIndex] = data[i];
            oddIndex++;
        }
    }

    return result;
}

// 배열 출력
void printArray(String title, int[] data) {

    System.out.print(title + " : ");

    for (int i = 0; i < data.length; i++) {
        System.out.print(data[i]);

        if (i < data.length - 1) {
            System.out.print(", ");
        }
    }

    System.out.println();
}
