// Parent class
class Shape {
    // Method to be overridden
    double area() {
        System.out.println("Area of Shape is undefined.");
        return 0;
    }

    // Method overloading (different parameters)
    double area(double side) {  // Square
        return side * side;
    }

    double area(double length, double breadth) {  // Rectangle
        return length * breadth;
    }
}

// Subclass Circle overriding area()
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    // Overriding method
    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// Subclass Rectangle overriding area()
class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    // Overriding method
    @Override
    double area() {
        return length * breadth;
    }
}

// Main class
public class PolymorphismDemo {
    public static void main(String[] args) {
        // Runtime Polymorphism (Overriding)
        Shape s1 = new Circle(5);   // Circle object
        Shape s2 = new Rectangle(4, 6); // Rectangle object

        System.out.println("Area of Circle: " + s1.area());
        System.out.println("Area of Rectangle: " + s2.area());

        // Compile-time Polymorphism (Overloading)
        Shape shape = new Shape();
        System.out.println("Area of Square (side=4): " + shape.area(4));
        System.out.println("Area of Rectangle (6x3): " + shape.area(6, 3));
    }
}
