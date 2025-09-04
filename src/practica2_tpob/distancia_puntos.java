package practica2_tpob;

import java.util.Scanner;

public class distancia_puntos {
	
	public static double calcularDistancia(double x1,double x2, double y1,double y2,double i1,double i2) {

		return 0.0;
	}
	
	

public static void main(String[] args) {
	
	Scanner sc= new Scanner(System.in);
	double x1,x2,x3 = 0,y1,y2,y3 = 0,c1,c2,c3;
	double ladoab = 0,aldoac,ladocb;
	double f1,f2,f3;
	double p1,p2,p3;
	double distAB, distBC, distCA;

	System.out.println("dame la ubicacion del punto a:");
	System.out.println("x1 = ");
	x1 = sc.nextFloat();
	System.out.println("y1= ");
	y1 = sc.nextFloat();
	
	System.out.println("dame la ubicacion del punto b:");
	System.out.println("x2 = ");
	x2 = sc.nextFloat();
	System.out.println("y2 = ");
	y2 = sc.nextFloat();
	
	System.out.println("dame la ubicacion del punto c:");
	System.out.println("x3 = ");
	c1 = sc.nextFloat();
	System.out.println("y3 = ");
	c2 = sc.nextFloat();
	
	p1 = Math.sqrt( Math.pow(x1-x2,2) + Math.pow(y1-y2,2));
	
	
	p2 = Math.sqrt (Math.pow(x3 - x2,2) + Math.pow(y3 - y2,2));
	
	
	p3 = Math.sqrt(Math.pow(x1 - x3,2) + Math.pow(y1 - y3,2));
	
	System.out.println("\n lado a:" + p1);
	System.out.println("\n lado b: " + p2);
	System.out.println("\n lado c: "+ p3 );
	
	if (p1 == p2 && p2 == p3 && p1 == p3) {
		System.out.println("triangulo equilatero");
	}
		
	if (p1 == p2 || p2 == p3 || p1 == p3) {
		System.out.println("triangulo iscoceles");
	}
	
	else {
		System.out.println("\n triangulo escaleno");
	}
		}
}
