package br.edu.faseh.maiormenor;

public class MaiorMenor {

    private int[] numeros;
    private int maiorValor;
    private int menorValor;

    public MaiorMenor(int[] numeros) {
        this.numeros = numeros;
    }


    public void calcularMaior() {
        maiorValor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maiorValor) {
                maiorValor = numeros[i];
            }
        }
    }


    public void calcularMenor() {
        menorValor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menorValor) {
                menorValor = numeros[i];
            }
        }
    }

    public int getMaiorValor() {
        return maiorValor;
    }

    public int getMenorValor() {
        return menorValor;
    }

    public int[] getNumeros() {
        return numeros;
    }
}
