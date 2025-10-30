package com.example.XMLMin.Util;

import org.springframework.stereotype.Component;

/**
 * Быстрая сортировка
 */
@Component
public class QuickSelect {

    public int findNthMin(int[] arr, int n) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Массив не может быть пустым");
        }
        if (n < 1 || n > arr.length) {
            throw new IllegalArgumentException("N должно быть от 1 до " + arr.length);
        }

        return quickSelect(arr, 0, arr.length - 1, n - 1);
    }

    private int quickSelect(int[] arr, int left, int right, int n) {
        if (left == right) {
            return arr[left];
        }

        int pivotIndex = partition(arr, left, right);

        if (n == pivotIndex) {
            return arr[n];
        } else if (n < pivotIndex) {
            return quickSelect(arr, left, pivotIndex - 1, n);
        } else {
            return quickSelect(arr, pivotIndex + 1, right, n);
        }
    }

    private int partition(int[] arr, int left, int right) {
        int pivot = arr[right];
        int i = left;

        for (int j = left; j < right; j++) {
            if (arr[j] <= pivot) {
                swap(arr, i, j);
                i++;
            }
        }

        swap(arr, i, right);
        return i;
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
