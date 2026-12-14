public class SummationTechniques {
	public static void main(String[] args) {
		
		System.out.println("\nSummation Techniques");
		System.out.println("Sum of integers up to number.");

		int number = 3;
		long total = sumFormula(number);

		System.out.println("Using sumFormula(): ");
		System.out.printf("number: %d\ntotal: %d\n\n", number, total);

		total = sumLoop(number);
		System.out.println("Using sumLoop(): ");
		System.out.printf("number: %d\ntotal: %d\n\n", number, total);

		total = sumNestedLoops(number);
		System.out.println("Using sumNestedLoops(): ");
		System.out.printf("number: %d\ntotal: %d\n\n", number, total);

	}


	static long sumFormula(int n) {
		return n * (n + 1) / 2;
	}


	static long sumLoop(int n) {
		int sum = 0;
		for (int i = 1; i <= n; i++) {
			sum += i;
		}
		return sum;
	}


	static long sumNestedLoops(int n) {
		long sum = 0;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				sum++;
			}
		}
		return sum;
	}

}