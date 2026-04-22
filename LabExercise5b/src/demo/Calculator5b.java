package demo;
//5b. AWT Calculator using ActionListener

import java.awt.*;
import java.awt.event.*;

public class Calculator5b extends Frame implements ActionListener {

 Label l1, l2, result;
 TextField t1, t2;
 Button add, sub, mul, div;

 public Calculator5b() {

     // Labels
     l1 = new Label("Enter First Number:");
     l2 = new Label("Enter Second Number:");
     result = new Label("Result:");

     // TextFields
     t1 = new TextField();
     t2 = new TextField();

     // Buttons
     add = new Button("+");
     sub = new Button("-");
     mul = new Button("*");
     div = new Button("/");

     // Set positions
     l1.setBounds(50, 50, 150, 30);
     t1.setBounds(200, 50, 100, 30);

     l2.setBounds(50, 100, 150, 30);
     t2.setBounds(200, 100, 100, 30);

     add.setBounds(50, 150, 50, 30);
     sub.setBounds(110, 150, 50, 30);
     mul.setBounds(170, 150, 50, 30);
     div.setBounds(230, 150, 50, 30);

     result.setBounds(100, 200, 200, 30);

     // Add listeners
     add.addActionListener(this);
     sub.addActionListener(this);
     mul.addActionListener(this);
     div.addActionListener(this);

     // Add components
     add(l1); add(t1);
     add(l2); add(t2);
     add(add); add(sub); add(mul); add(div);
     add(result);

     // Frame settings
     setSize(350, 300);
     setLayout(null);
     setTitle("AWT Calculator");
     setVisible(true);

     // Close window
     addWindowListener(new WindowAdapter() {
         public void windowClosing(WindowEvent we) {
             dispose();
         }
     });
 }

 // Event Handling
 public void actionPerformed(ActionEvent e) {

     try {
         double num1 = Double.parseDouble(t1.getText());
         double num2 = Double.parseDouble(t2.getText());
         double res = 0;

         if (e.getSource() == add) {
             res = num1 + num2;
         } else if (e.getSource() == sub) {
             res = num1 - num2;
         } else if (e.getSource() == mul) {
             res = num1 * num2;
         } else if (e.getSource() == div) {
             res = num1 / num2;
         }

         result.setText("Result: " + res);

     } catch (Exception ex) {
         result.setText("Invalid Input!");
     }
 }

 public static void main(String[] args) {
     new Calculator5b();
 }
}