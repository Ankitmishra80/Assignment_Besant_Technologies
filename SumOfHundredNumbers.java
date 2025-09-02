public class SumOfHundredNumbers {
    public static void main(String[] args) {
        int sum = 0;

        // Loop from 1 to 100
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }

        // Output the result
        System.out.println("The sum of the first 100 numbers is: " + sum);
    }
}
