public class Main {
    public static void main(String[] args) {

        Numeric<Double> n1 = new Numeric<>(9.76);
        Numeric<Float> n2 = new Numeric<>(-9.76f);

        System.out.println("Reciprocal: " + n1.getReciprocal());
        System.out.printf("Fraction: %.2f\n", n1.getFraction());
        System.out.println("Abs equal: " + n1.isAbsEqual(n2));
    }
}