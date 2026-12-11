/**
 * 冒泡排序（Bubble Sort）
 *
 * 思路：重复遍历待排序序列，每次比较相邻两个元素，若顺序错误就交换，
 *      每完成一轮遍历，未排序区间中最大的元素会被"冒泡"到末尾。
 *
 * 复杂度：最好 O(n)（已有序，优化版提前退出），平均/最坏 O(n^2)
 * 空间：O(1)，稳定排序
 *
 * 作者：FDE WorkMate
 */
public class BubbleSort {

    /** 基础版冒泡排序：原地升序 */
    public static void sort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    /** 优化版：若某轮没有发生交换，说明已经有序，提前退出 */
    public static void sortOptimized(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    public static void main(String[] args) {
        int[] data = {5, 2, 9, 1, 5, 6, -3, 0};
        System.out.println("排序前：" + java.util.Arrays.toString(data));
        sortOptimized(data);
        System.out.println("排序后：" + java.util.Arrays.toString(data));
    }
}
