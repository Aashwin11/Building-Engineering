package calculator;

public class Main {

    public static void main(String[] args) {

        int sum = MathUtils.add(10, 20);
        int product = MathUtils.multiply(10, 20);

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);
    }
}
