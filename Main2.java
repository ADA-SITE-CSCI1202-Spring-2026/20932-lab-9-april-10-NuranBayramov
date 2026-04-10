public class Main2 {
    public static void main(String[] args) {
        Pair<String, Integer> p1 = new Pair<>("Age", 20);
        Pair<Integer, String> p2 = new Pair<>(1, "Hello");

        System.out.println(p1);
        System.out.println("Key: " + p1.getKey());
        System.out.println("Value: " + p1.getValue());

        System.out.println();

        System.out.println(p2);
        System.out.println("Key: " + p2.getKey());
        System.out.println("Value: " + p2.getValue());
    }
}