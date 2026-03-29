
/**
 time complexity: O(n)
 метод вызывает сам себя n раз, каждый раз выполняя умножение и сложение за O(1)
 space complexity: O(n)
 глубина стека вызовов (call stack) достигает n из за рекурсивных вызовов */

public static int sumOfSquares(int n) {
    if (n <= 0) {
        return 0;
    }
    return (n * n) + sumOfSquares(n - 1);
}

void main() {
    int n = 4;
    System.out.println("Sample Input: n = " + n);
    System.out.print("Sample Output: ");
    System.out.println(sumOfSquares(n));
}
