package view;

import model.*;

public class Main {
    public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();

        Rectangle rect = new Rectangle(5, 10);
        Circle circle = new Circle(8.5);
        Square square = new Square(12);
        Triangle triangle = new Triangle(6, 8);

        System.out.println("Area do Retangulo: " + calc.calculateArea(rect));
        System.out.println("Area do CIrculo: " + calc.calculateArea(circle));
        System.out.println("Area do Quadrado: " + calc.calculateArea(square));
        System.out.println("Area do Triangulo: " + calc.calculateArea(triangle));
    }
}
