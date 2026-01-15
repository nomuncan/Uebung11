package h3;

import java.util.Arrays;

public class H3_main {

	public static int[] merge(int[] arr1, int[] arr2) {

		int[] result = new int[arr1.length + arr2.length];
		int i = 0, j = 0, k = 0;

		while (i < arr1.length && j < arr2.length) {
			if (arr1[i] <= arr2[j]) {
				result[k++] = arr1[i++];
			} else {

				result[k++] = arr2[j++];

			}
		}

		while (i < arr1.length) {
			result[k++] = arr1[i++];
		}

		while (j < arr2.length) {
			result[k++] = arr2[j++];
		}

		return result;
	}

	public static int[] mergeSort(int[] array) {
		int n = array.length;
		if (n <= 1)
			return array;

		int mitte = (n / 2);
		int[] arr1 = Arrays.copyOfRange(array, 0, mitte);
		int[] arr2 = Arrays.copyOfRange(array, mitte, n);
		arr1 = mergeSort(arr1);
		arr2 = mergeSort(arr2);

		return merge(arr1, arr2);

	}

	public static void main(String[] args) {

	}

}
