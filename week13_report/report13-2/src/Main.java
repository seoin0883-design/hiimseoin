
void main(String[] args) {

    int[][][] array = {
            {
                    {2, 4, 5},
                    {8, 7, 6}
            },
            {
                    {3, 5, 6},
                    {9, 12, 10}
            }
    };

    System.out.println("******* Source data *******");

    for (int i = 0; i < array.length; i++) {
        for (int j = 0; j < array[i].length; j++) {
            for (int k = 0; k < array[i][j].length; k++) {
                System.out.print(array[i][j][k] + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }

    triple(array);

    System.out.println("******* Triple data *******");

    for (int i = 0; i < array.length; i++) {
        for (int j = 0; j < array[i].length; j++) {
            for (int k = 0; k < array[i][j].length; k++) {
                System.out.print(array[i][j][k] + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

// 1. 개별 원소 전달
int triple(int value) {
    return value * 3;
}

// 2. 1차원 배열 전달
void triple(int[] array) {
    for (int i = 0; i < array.length; i++) {
        array[i] = triple(array[i]);
    }
}

// 3. 2차원 배열 전달
void triple(int[][] array) {
    for (int i = 0; i < array.length; i++) {
        triple(array[i]);
    }
}

// 4. 3차원 배열 전체 전달
void triple(int[][][] array) {
    for (int i = 0; i < array.length; i++) {
        triple(array[i]);
    }
}
