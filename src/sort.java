import java.util.Scanner;

public class sort {
	public static void main(String[] args) {
			Scanner scan = new Scanner(System.in);
			
			System.out.print("Dizinin boyutunu giriniz : ");
			int size = scan.nextInt();
			
			int[] numbers = new int[size];
			
			System.out.println("Dizinin elemanlarını giriniz : ");
			for (int i = 0; i < size; i++) {
				numbers[i] = scan.nextInt();
				
				
			}
			
			int n = numbers.length;
			for (int i = 0; i < n- 1; i++) {
				int minIndex = i;
				for (int j = i+1; j < n; j++) {
					if (numbers[j] < numbers[minIndex]) {
						minIndex = j ;
					}
				}
				//swap
				int temp = numbers[minIndex];
				numbers[minIndex]= numbers[i];
				numbers[i]=temp;
			}
			for (int k = 0; k < n; k++) {
				System.out.print(numbers[k]+" ");
			}
			
	}
}
