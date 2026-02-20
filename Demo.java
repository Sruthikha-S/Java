import java.util.Scanner;
class Demo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        if (num1 > num2) {
            System.out.println("number 1 is greater");
        } else {
            System.out.println("number 2 is greater");
        }
        scan.close();  // Good practice to close scanner
    } 
}
 