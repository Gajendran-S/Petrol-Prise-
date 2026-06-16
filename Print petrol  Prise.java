public class Main {
    public static void main(String[] args) {
        int[] petrolPrice = {102, 103, 101, 104, 105};

        for (int i = 0; i < petrolPrice.length; i++) {
            System.out.println("Day " + (i + 1) + ": ₹" + petrolPrice[i]);
        }
    }
}