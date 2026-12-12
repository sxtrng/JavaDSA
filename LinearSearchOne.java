public class LinearSearchOne {
	public static void main(String[] args) {
		
		int[] elements = {2, 3, 4, 9, 6};
        int findValue = 3;
        int numberOfElements = elements.length;


        System.out.println(linearSearch(elements, numberOfElements, findValue));

        findValue = 30;

        System.out.println(linearSearch(elements, numberOfElements, findValue));

	}


	static boolean linearSearch(int[] array, int number, int key) {
		for (int index = 0; index < number; index++) {
			if (array[index] == key) {
				return true;
			} 
		}
		return false;
	}


}
