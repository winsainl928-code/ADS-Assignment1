/**
 time complexity: O(n)
 рекурсия срабатывает n + 1 раз. вызов Math.pow работает за O(1)
 space complexity: O(n)
 максимальная глубина рекурсивного стека равна n + 1*/

public static int sumOfPowers(int b, int n) {
    if (n < 0) {
        return 0;
    }
    return (int) Math.pow(b, n) + sumOfPowers(b, n - 1);
}

void main() {
    int b = 4;
    int n = 3;
    System.out.println("Sample Input: b = " + b + ", n = " + n);
    System.out.print("Sample Output: ");
    System.out.println(sumOfPowers(b, n));
}
