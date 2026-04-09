import java.util.Scanner; // Required for user input

public class HelloApp {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = myScanner.nextLine();

        System.out.println("Hello, " + name + "!");

        myScanner.close();
    }
}


