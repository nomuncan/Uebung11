package p1;

public class P1_main {

		public static int potenz_rek(int a, int b) {
		if (b == 1) {
			return a;
		}
		return a * potenz_rek(a, b - 1);

	}
		public static int potenz_itt(int a, int b) {
		int k = 1;
		for (int i = 0; i < b; i++) {
			k = a * k;
		}
		return k;

	}



	

	public static void main(String args[]) {

	}

}
