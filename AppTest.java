public class AppTest {
    public static void main(String[] args) {
       int a = 15;
       int b = 20;
         int sum = a + b;
         System.out.println("Testingjava application ");
         System.out.println("First number is: " + a);
         System.out.println("Second number is: " + b);
         System.out.println("Sum of two numbers is: " + sum);
         if (sum == 35) {
             System.out.println("Test Passed");
         } else {
             throw new RuntimeException("Test Failed");
         }
    }
}
