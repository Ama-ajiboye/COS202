class Animal {
        void speak() {
            System.out.println("This animal makes a sound");
        }
    }

    class Dog extends Animal {
        void bark() {
            System.out.println("Dog barks");
        }
    }

    public class Single {
        public static void main(String[] args) {
            Dog d = new Dog();

            d.speak();
            d.bark();
        }
    }
