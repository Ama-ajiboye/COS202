class Car {
    void drive() {
        System.out.println("A car can Drive");
    }
}

class Toyota extends Car {
    void fuel() {
        System.out.println("It does not consume much fuel");
    }
}

class Honda extends Toyota {
    void maintain() {
        System.out.println("It is easy to maintain");
    }
}

public class Multilevel {
    public static void main(String[] args) {
        Honda honda = new Honda();
        honda.drive();
        honda.fuel();
        honda.maintain();
    }
}
