package mx.edu.itses.poo.ibmy.contador;

import java.awt.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Contador {
    private static int count = 0;
    private static JLabel counterLabel;

    public static void main(String[] args) {
        // Crear el frame
        JFrame frame = new JFrame("Contador");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 150);
        frame.setLayout(new FlowLayout());
        frame.setLocationRelativeTo(null);

        // Etiqueta para mostrar el contador
        counterLabel = new JLabel("0");
        counterLabel.setFont(new Font("Arial", Font.BOLD, 48));
        
        // Botones
        JButton decrementButton = new JButton("-");
        JButton resetButton = new JButton("Reset");
        JButton incrementButton = new JButton("+");

        // Agregar listeners a los botones
        decrementButton.addActionListener(e -> {
            count--;
            counterLabel.setText(Integer.toString(count));
        });

        resetButton.addActionListener(e -> {
            count = 0;
            counterLabel.setText(Integer.toString(count));
        });

        incrementButton.addActionListener(e -> {
            count++;
            counterLabel.setText(Integer.toString(count));
        });

        // Agregar componentes al frame
        frame.add(decrementButton);
        frame.add(resetButton);
        frame.add(incrementButton);
        frame.add(counterLabel);
        
        // Hacer el frame visible
        frame.setVisible(true);
    }
}
