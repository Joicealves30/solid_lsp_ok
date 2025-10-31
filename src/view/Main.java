package view;

import model.Rectangle;
import model.Square;
import model.Shape;

public class Main {
    public static void main(String[] args) {
        // Create a rectangle
        Shape rectangle = new Rectangle(5.0, 10.0);
        System.out.println("Rectangle area: " + rectangle.getArea());

        // Create a square
        Shape square = new Square(3.0);
        System.out.println("Square area: " + square.getArea());

       
        Shape[] shapes = {rectangle, square};
        printAreas(shapes);
    }

    private static void printAreas(Shape[] shapes) {
        for (Shape shape : shapes) {
            System.out.println("Area of " + shape.getClass().getSimpleName() + ": " + shape.getArea());
        }
    }
}