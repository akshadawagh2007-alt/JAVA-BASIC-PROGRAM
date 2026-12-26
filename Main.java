
class Animal {
    void type() {
        System.out.println("Animals are pets or wild");
    }
}
class Dog extends Animal {
    void bark() {
        type();
        System.out.println("Dog is barking");
    }
}
public class Main {

    public static void main(String[] args) {

        Dog d = new Dog();
        d.bark();
    }
}