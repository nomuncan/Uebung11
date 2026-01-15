package h2;

public class H2_main {

	private static long[] cache = new long[1000];

	public static void benchmark(int n) {

		double t1, t2;
		long result;

		t1 = System.nanoTime();
		result = fibonacci(n);
		t2 = System.nanoTime();
		System.out.println("n: " + n);
		System.out.println("fibonacci: " + result);
		System.out.println("Elapsed nanoseconds (fibonacci): " + (t2 - t1));

		for (int i = 0; i < cache.length; i++) {
            cache[i] = 0;
        }
        
        t1 = System.nanoTime();
        result = fibonacciCached(n);
        t2 = System.nanoTime();

        System.out.println("fibonacciCached: " + result);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (t2-t1));
        
		
		
		
		
		t1 = System.nanoTime();
		fibonacciIterative(n);
		t2 = System.nanoTime();
		System.out.println("fibonacciIterative: " + result);
		System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (t2 - t1));

	}

	public static long fibonacci(int n) {

		if (n == 1 || n == 2)
			return 1;
		return fibonacci(n - 1) + fibonacci(n - 2);
	}

	public static long fibonacciCached(int n) {

		if (n == 1 || n == 2)
			return 1;
		
	
        if (n < cache.length && cache[n] != 0) {
            return cache[n];
        }
         
     
        long result = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        
  
        if (n < cache.length) {
            cache[n] = result;
        }
        
        return result;
	}

	public static long fibonacciIterative(int n) {
		if (n == 1 || n == 2)
			return 1;

		long F1 = 1;
		long F2 = 1;

		for (int i = 2; i < n; i++) {
			long Fn = F1 + F2;
			F2 = F1;
			F1 = Fn;
		}
		return F1;

	}

	public static void main(String[] args) {
	
	}

}
