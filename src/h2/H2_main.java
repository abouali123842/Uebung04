package h2;

public class H2_main {

	public static void main(String[] args) {
		boolean x=false, y=false;
		boolean a = false, b=false, c=false;
		int input = 10;
		if ((input == 10) || (input == 11)) {
			x = true;
		} 

			if ((input == 11) || (input == 1)) {
				y = true;
			} 
				if ((x == true) && (y == true)) {
					a = true;
				}  if ((x == true) || !x&&y||x&&!y) {
					b = true;
				}if (y == true) {
						c = false;
					} else if (y == false) {
						c = true;

					}System.out.println("input="+input);System.out.println("x="+x);System.out.println("y="+y);System.out.println("a="+a);System.out.println("b="+b);System.out.println("c="+c);

				}

}


