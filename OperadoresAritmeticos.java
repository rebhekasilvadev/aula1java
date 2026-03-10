package pctOperadoresAritmeticos;

public class OperadoresAritmeticos {

	public static void main(String[] args) {
	
		double  num1 = 5, num2= 2;
            int num3 = 1; 
		
		System.out.println("\n Operadores: ");
		System.out.println("\n "+ num1 + "+" + num2 +" = "+ (num1+num2));
		System.out.println("\n "+ num1 + "-" + num2 +" = "+ (num1-num2));
		System.out.println("\n "+ num1 + "*" + num2 +" = "+ (num1*num2));
		System.out.println("\n "+ num1 + "/" + num2 +" = "+ (num1/num2));
		System.out.println("\n "+ num1 + "%" + num2 +" = "+ (num1%num2));
	
	
	System.out.println("\n num3 =" + num3);
	num3++;
	System.out.println("\n incremento " + num3);
	num3--;
	System.out.println("\n decremento " + num3);
	
	}

}
