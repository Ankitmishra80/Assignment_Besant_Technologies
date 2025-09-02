public class OverloadingExample {

    // Method with one int parameter
    void display(int a) {
        System.out.println("Displaying one integer: " + a);
    }

    // Method with two int parameters
    void display(int a, int b) {
        System.out.println("Displaying two integers: " + a + " and " + b);
    }

    // Method with one String parameter
    void display(String message) {
        System.out.println("Displaying a string: " + message);
    }

    public static void main(String[] args) {
        OverloadingExample obj = new OverloadingExample();

        obj.display(5);                 // Calls method with one int
        obj.display(10, 20);            // Calls method with two ints
        obj.display("Hello Java");      // Calls method with String
    }
}
