public class Calculater {
	
	void add(double decimal1,double decimal2) {
		double answer = decimal1 + decimal2;
		System.out.println(answer);
	}
	
	void sub(double decimal1,double decimal2) {
		double answer = decimal1 - decimal2;
		System.out.println(answer);
	}
	
	void mul(double decimal1,double decimal2) {
		double answer = decimal1 * decimal2;
		System.out.println(answer);
	}
	
	void div(double decimal1,double decimal2) {
		double answer = decimal1 / decimal2;
		System.out.println(answer);
	}
	
    void squareNumber(double decimal) {
        double answer = decimal * decimal;
        System.out.println("答え: " + answer);
    }

    void factorial(int value) {
        long answer = 1L;
        while (value > 1) {
            answer *= value;
            value--;
        }
        System.out.println("答え: " + answer);
    }

    boolean back(double num) {
        return num != 0;
    }
}
