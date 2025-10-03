import java.util.Scanner;

public class CalculaterApp {
    public static void main(String[] args) {
        Calculater calculater = new Calculater();
        Scanner sc = new Scanner(System.in);

        System.out.println("----------------------");
        System.out.println("-電卓アプリケーション-");
        System.out.println("----------------------");

        while (true) {
        	
            System.out.println("実行する計算を1つ選んでください。");
            System.out.println("0:メニューに戻る");
            System.out.println("1:足し算");
            System.out.println("2:引き算");
            System.out.println("3:掛け算");
            System.out.println("4:割り算");
            System.out.println("5:平方数を求める");
            System.out.println("6:階乗");
            System.out.println("7:終了");

            int input = Integer.parseInt(sc.nextLine());

            if (input == 7) {
                System.out.println("計算を終了します。");
                break;
                
            } else if (input == 1) { 	
            		while (true) {
	            		System.out.println("一つ目の数字を入力してください（0で戻る）:");
	            		double argument1 = Double.parseDouble(sc.nextLine());
	            		System.out.println("二つ目の数字を入力してください:");
	            		double argument2 = Double.parseDouble(sc.nextLine());
	            		if(!calculater.back(argument1)) break;
	            		calculater.add(argument1, argument2);
            		}
            } else if (input == 2) { 	
            		while (true) {
			        	System.out.println("一つ目の数字を入力してください（0で戻る）:");
			        	double argument1 = Double.parseDouble(sc.nextLine());
			        	System.out.println("二つ目の数字を入力してください:");
			        	double argument2 = Double.parseDouble(sc.nextLine());
			        	if(!calculater.back(argument1)) break;
			        	calculater.sub(argument1, argument2);
            		}
		    } else if (input == 3) { 
		    		while (true) {
				    	System.out.println("一つ目の数字を入力してください（0で戻る）:");
				    	double argument1 = Double.parseDouble(sc.nextLine());
				    	System.out.println("二つ目の数字を入力してください:");
				    	double argument2 = Double.parseDouble(sc.nextLine());
				    	if(!calculater.back(argument1)) break;
				    	calculater.mul(argument1, argument2);
		    		}
			} else if (input == 4) { 	
				while (true) {
					System.out.println("一つ目の数字を入力してください（0で戻る）:");
					double argument1 = Double.parseDouble(sc.nextLine());
					System.out.println("二つ目の数字を入力してください:");
					double argument2 = Double.parseDouble(sc.nextLine());
					if(!calculater.back(argument1)) break;

					if (argument2 == 0) {
				        System.out.println("0で割ることはできません。");
				        continue;
				    }
					calculater.div(argument1, argument2);
				}
			} else if (input == 5) {
                while (true) {
                    System.out.println("数字をひとつ入力してください（0で戻る）:");
                    double argument = Double.parseDouble(sc.nextLine());
                    if (!calculater.back(argument)) break;
                    calculater.squareNumber(argument);
                }
                
            } else if (input == 6) {
                while (true) {
                    System.out.println("正の整数をひとつ入力してください（0で戻る）:");
                    int argument2 = Integer.parseInt(sc.nextLine());
                    if (!calculater.back(argument2)) break;
                    calculater.factorial(argument2);
                }
                
            } else if (input == 0) {
                continue;
                
            } else {
                System.out.println("0～7の中から選んでください。");
            }
        }

        sc.close();
    }
}
