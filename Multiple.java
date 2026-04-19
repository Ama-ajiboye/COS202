interface Creature {
    void eat();
}

interface WildAnimal {
    void hunts();
}

class Bear implements Creature, WildAnimal {

    public void eat() {
        System.out.println("Bear eats");
    }

    public void hunts() {
        System.out.println("Bear hunts");
    }
}

public class Multiple {
    public static void main(String[] args) {
        Bear bear = new Bear();
        bear.eat();
        bear.hunts();
    }
}