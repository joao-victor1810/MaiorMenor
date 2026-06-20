package br.edu.faseh.maiormenor;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        int tamanho = 10;
        int[] numeros = new int[tamanho];


        for (int i = 0; i < tamanho; i++) {
            numeros[i] = random.nextInt(100);
        }

        System.out.print("Array gerado: [");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i]);
            if (i < numeros.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");


        MaiorMenor maiorMenor = new MaiorMenor(numeros);

        maiorMenor.calcularMaior();
        maiorMenor.calcularMenor();

        System.out.println("Maior valor: " + maiorMenor.getMaiorValor());
        System.out.println("Menor valor: " + maiorMenor.getMenorValor());
    }
}
