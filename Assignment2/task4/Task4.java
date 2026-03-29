import java.util.Scanner;

/**
 time complexity: O(N)
 функция вызывается ровно N раз для считывания и вывода N чисел
 space complexity: O(N)
 состояние программы для каждого из N чисел сохраняется в стеке до достижения базового случая */

public static void reverseSequence(int n, Scanner scanner) {
    if (n <= 0) {
        return;
    }
    int num = scanner.nextInt();
    reverseSequence(n - 1, scanner);
    System.out.print(num + " ");
}

void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Sample Input:");

    if (scanner.hasNextInt()) {
        int n = scanner.nextInt();
        System.out.print("Sample Output: ");
        reverseSequence(n, scanner);
        System.out.println();
    }

    scanner.close();
}
