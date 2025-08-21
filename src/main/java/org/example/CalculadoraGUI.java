package org.example;

import javax.swing.*;
import java.awt.event.*;

public class CalculadoraGUI extends JFrame {
    private JTextField txtNum1, txtNum2, txtResultado;
    private JButton btnSumar, btnRestar, btnMultiplicar, btnDividir;

    public CalculadoraGUI() {
        // Configuración de ventana
        setTitle("Calculadora POO");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Etiquetas y campos de texto
        JLabel lbl1 = new JLabel("Número 1:");
        lbl1.setBounds(20, 20, 100, 25);
        add(lbl1);

        txtNum1 = new JTextField();
        txtNum1.setBounds(120, 20, 200, 25);
        add(txtNum1);

        JLabel lbl2 = new JLabel("Número 2:");
        lbl2.setBounds(20, 50, 100, 25);
        add(lbl2);

        txtNum2 = new JTextField();
        txtNum2.setBounds(120, 50, 200, 25);
        add(txtNum2);

        JLabel lblRes = new JLabel("Resultado:");
        lblRes.setBounds(20, 150, 100, 25);
        add(lblRes);

        txtResultado = new JTextField();
        txtResultado.setBounds(120, 150, 200, 25);
        txtResultado.setEditable(false);
        add(txtResultado);

        // Botones
        btnSumar = new JButton("Sumar");
        btnSumar.setBounds(20, 90, 100, 30);
        add(btnSumar);

        btnRestar = new JButton("Restar");
        btnRestar.setBounds(130, 90, 100, 30);
        add(btnRestar);

        btnMultiplicar = new JButton("Multiplicar");
        btnMultiplicar.setBounds(240, 90, 120, 30);
        add(btnMultiplicar);

        btnDividir = new JButton("Dividir");
        btnDividir.setBounds(370, 90, 100, 30);
        add(btnDividir);

        // Acciones de los botones
        btnSumar.addActionListener(e -> operar("sumar"));
        btnRestar.addActionListener(e -> operar("restar"));
        btnMultiplicar.addActionListener(e -> operar("multiplicar"));
        btnDividir.addActionListener(e -> operar("dividir"));
    }

    // Método para manejar operaciones
    private void operar(String operacion) {
        try {
            double n1 = Double.parseDouble(txtNum1.getText());
            double n2 = Double.parseDouble(txtNum2.getText());

            Calculadora calc = new Calculadora(n1, n2);
            double resultado = 0;

            switch (operacion) {
                case "sumar": resultado = calc.sumar(); break;
                case "restar": resultado = calc.restar(); break;
                case "multiplicar": resultado = calc.multiplicar(); break;
                case "dividir": resultado = calc.dividir(); break;
            }

            txtResultado.setText(String.valueOf(resultado));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método main para ejecutar
    public static void main(String[] args) {
        new CalculadoraGUI().setVisible(true);
    }
}
