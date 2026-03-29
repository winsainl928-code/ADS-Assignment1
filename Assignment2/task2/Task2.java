/**
 time complexity: O(n)
 алгоритм обрабатывает n элементов, совершая n рекурсивных вызовов
 space complexity: O(n)
 стек вызовов хранит состояние для n рекурсивных вызовов */

public static int sumOfArray(int[] arr, int n) {
    if (n <= 0) {
        return 0;
    }
    return arr[n - 1] + sumOfArray(arr, n - 1);
}

void main() {
    int[] arr = {1, 2, 3, 4, 5, 6};
    int n = 3;
    System.out.println("Sample Input: arr = [1, 2, 3, 4, 5, 6], n = " + n);
    System.out.print("Sample Output: ");
    System.out.println(sumOfArray(arr, n));
}
