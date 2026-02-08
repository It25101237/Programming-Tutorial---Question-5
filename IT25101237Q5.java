class calculator{
	
	int add(int a, int b){
		return a + b; 
	}
	
	int multiply(int a, int b){
		return a * b;
	}
	
	int square(int a){
		return a * a;
	}
}


public class IT25101237Q5{
	public static void main(String[] args){
		
		calculator calc = new calculator();
		
		int product1 = calc.multiply(3, 4);
		int product2 = calc.multiply(5, 7);
		int sum1 = calc.add(product1, product2);
		int result1 = calc.square(sum1);
		
		System.out.println("result of (3*4 + 5*7)^2 = " +  result1);
		
		int sum2 = calc.add(4, 7);
		int sum3 = calc.add(8, 3);
		int square1 = calc.square(sum2);
		int square2 = calc.square(sum3);
		int result2 = calc.add(square1, square2);
		
		System.out.println("result of (4+7)^2 +(8+3)^2 = " +  result2);
	}
}