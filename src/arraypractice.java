package practice;

import java.util.Random;

public class arraypractice {
	// declarar un amatrix de 4X3 d'enters
	// Funcio para omplirla amb numeros aleatoris de 10 a 50
	// Funcio que em dipu ek numero mes gran
	// Created a random object for my matrix.
	static Random r = new Random();

	public static void main(String[] args) {
		int[][] matEnter = new int[4][3];
		omplirMat(matEnter);
		mostrarmatriu(matEnter);

		System.out.println(dipui(matEnter));

	}

	// Filled my matrix with the random numbers
	public static void omplirMat(int[][] m) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = r.nextInt(10) + 40;
			}

		}
	}

	// Buscar el matrix mas gran
	// Created a temp to store the highest number..
	public static int dipui(int[][] m) {
		int temp = m[0][0];
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {

				if (m[i][j] > temp) {
					temp = m[i][j];
				}
			}
		}
		return temp;
	}

	// Display the matrix
	public static void mostrarmatriu(int[][] m) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}
	}

}
