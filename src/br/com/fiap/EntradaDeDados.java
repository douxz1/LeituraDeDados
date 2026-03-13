package br.com.fiap;

import java.util.Scanner;

public class EntradaDeDados {
    public static void main(String[] args) {
        int number1, number2, resultado;
        Scanner scanner; //declarando um objeto
    try {
        scanner = new Scanner(System.in);
        System.out.println("Digite um número inteiro: ");
        number1 = scanner.nextInt();
        System.out.println("Digite outro número Inteiro");
        number2 = scanner.nextInt();
        resultado = number1 + number2;
        System.out.println("Esse é seu resultado do primeiro número inteiro: " + number1 + "\nEsse é seu resultado do segundo número inteiro: " + number2 + "\nResultado: " + resultado);
    } catch (Exception e) {
        System.out.println("Não faz isso jumento! É apenas números inteiros");
    }

    }
}
