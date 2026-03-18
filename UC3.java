public class HelloApp {

    public static void main(String[] args) {        if (args.length > 0) {
            String name = args[0];   // first argument
            System.out.println("Hello, " + name + "!");
        } 
        else {
            System.out.println("Please provide a name.");
        }

    }
}