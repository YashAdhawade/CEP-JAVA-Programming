// Parent class (Level 1)
class Animal {
    void eat() {
        System.out.println("Animals can eat.");
    }
}

// Child class (Level 2) inheriting from Animal
class Mammal extends Animal {
    void walk() {
        System.out.println("Mammals can walk.");
    }
}

// Child class (Level 3) inheriting from Mammal
class Dog extends Mammal {
    void bark() {
        System.out.println("Dog barks.");
    }
}

// Main class to run the program
public class MultilevelInheritanceExample {
    public static void main(String[] args) {
        Dog dog = new Dog();

        // Methods from all levels
        dog.eat();   // from Animal
        dog.walk();  // from Mammal
        dog.bark();  // from Dog
    }
}
