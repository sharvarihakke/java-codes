public class DecisionMaking {
    public static void main(String[] args) {

        System.out.println("******* If Statement *******\n");
        int age = 19;
        if (age > 20) {
            System.out.println("Eligible for voting");
        } else {
            System.out.println("Not Eligible for voting");
        }

        System.out.println("\n******* Even Odd *******\n");
        if (10 % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}