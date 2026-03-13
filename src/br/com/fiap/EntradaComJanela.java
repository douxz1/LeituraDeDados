package br.com.fiap;

import javax.swing.*;

public class EntradaComJanela {
    public static void main(String[] args) {
    int number1, number2, resultado;
    String auxiliar;
    try {
        auxiliar = JOptionPane.showInputDialog("Digite um número inteiro: ");
        number1 = Integer.parseInt(auxiliar);
        auxiliar = JOptionPane.showInputDialog("Digite um número Inteiro: ");
        number2 =  Integer.parseInt(auxiliar);
        resultado = number1 + number2;
        JOptionPane.showMessageDialog(null, "valor 1" + number1 + "\nValor 2:" +number2 + "\nSomatório: " + resultado) ;
        JOptionPane.showMessageDialog(null, "Esse é seu resultado: ");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erro 496");

    }
    }
}
