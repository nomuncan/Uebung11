package p2;

public class P2_main {

	public static int log2_itt(int x) {
		if (x == 1)
			return 0;
		int k = 1;
		while (x != 2) {
			x = x / 2;
			k = k + 1;
		}
		return k;

	}

	public static int log2_rek(int x) {
		if (x == 2)
			return 1;
		return 1 + log2_rek(x / 2);

	}

	public static void main(String[] args) {

		System.out.println(log2_itt(1024));
		System.out.println(log2_rek(1024));

	}

}
