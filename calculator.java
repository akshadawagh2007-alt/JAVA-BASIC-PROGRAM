public class calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        calculator calc = new calculator();
        int sum = calc.add(4, 6);

        int product = multiply(4, 7);

        System.out.println("Addition: " + sum);
        System.out.println("Multiplication: " + product);
    }
}