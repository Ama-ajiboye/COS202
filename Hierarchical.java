class Student {
    void learn() {
        System.out.println("All students learn");
    }
}

class Males extends Student {
    void male() {
        System.out.println("Males stay at the boys' hostel");
    }
}

class Females extends Student {
    void female() {
        System.out.println("Females stay at the girls' hostel");
    }
}

public class Hierarchical {
    public static void main(String[] args) {
        Males males = new Males();
        Females females = new Females();

        males.learn();
        males.male();

        females.learn();
        females.female();
    }
}