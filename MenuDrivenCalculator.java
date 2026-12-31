import java.util.Scanner;

public class MenuDrivenCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n -----Driven Calculation Menu----- :");
            System.out.println("1.Addition Two Numbers");
            System.out.println("2.Subtraction Two Numbers");
            System.out.println("3.multiplication Two Numbers");
            System.out.println("4.Division Two Numbers");
            System.out.println("5. Modulus of Two Numbers");
            System.out.println("6.Exits");
            System.out.println(" Please Choose Options From 1-6 : ");

            int choice = sc.nextInt();

            if (choice == 6) {
                System.out.println("Exit From Driven Menu Or Program will be Stopped....");
                running = false;
                break;
            }
            if (choice >= 1 && choice <= 6) {
                System.out.println("Enter First Number = ");
                double num1 = sc.nextDouble();
                System.out.println("Enter Second Number = ");
                double num2 = sc.nextDouble();
                switch (choice) {
                    case 1:

                        System.out.println("Addition Result Of Two Number = " + (num1 + num2));
                        break;
                    case 2:
                        System.out.println("results = " + (num1 - num2));
                        break;
                    case 3:
                        System.out.println("results = " + (num1 * num2));
                        break;
                    case 4:
                        System.out.println("results = " + (num1 / num2));
                        break;
                    case 5:
                        System.out.println("results (GIve Only Reminder) = " + (num1 % num2));
                        break;
                    case 6:
                        System.out.println("Exits From Driven Menu");
                        break;
                }


            } else {
                System.out.println("Error in Program.....");

            }
        }
        sc.close();
    }
}
