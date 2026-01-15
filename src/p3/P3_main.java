package p3;

public class P3_main {

	public static double verzinsung(double K, int n) {

		if (n == 0)
			return K;
		return 1.05 * verzinsung(K, n - 1);

	}

	public static void main(String[] args) {

		
		System.out.println(verzinsung(1004.0, 10));
		
	}

}
