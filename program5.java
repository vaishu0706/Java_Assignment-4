import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Day");
		int day = sc.nextInt();
		int i = day;
		while(i!=0) {
			System.out.println(i+"days remaining");
			i--;
			if(i==0) {
				System.out.println(i+ " days assignment is overdue");
			}
		}
	}
}
