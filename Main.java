public class Main {

    public static void main(String[] args) {


        Bird bird = new Bird("Bird");
        bird.makeSound();
        bird.fly();

        System.out.println("------------------");

        Animal dog = new Dog("Dog");
        Animal cat = new Cat("Cat");

        dog.makeSound();
        cat.makeSound();
    }
}
