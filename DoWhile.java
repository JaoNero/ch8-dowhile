import java.util.Scanner;

void main() {
    Scanner SC = new Scanner(System.in);

    IO.println("Number 1 ");
    int num1 = SC.nextInt();
    IO.println("Number 2 ");
    int num2 = SC.nextInt();
    int result = 0;
    int choice;

    do {
        IO.println("1. Add ");
        IO.println("2. Multiply ");
        IO.println("3. Subtract ");
        IO.println("0. Exit");
        IO.print("pls choose (Number)");
        choice = SC.nextInt();
        // switch (choice) {
        // case 1: result = num1 + num2; break;
        // case 2: result = num1 * num2; break;
        // case 3: result = num1 - num2; break;
        // default: result = 0; break;
        // }
        result = switch (choice){
            case 1 -> num1 + num2;
            case 2 -> num1 * num2;
            case 3 -> num1 - num2;
            default -> 0;
        };
        IO.println("Result : " + result);
    } while (choice != 0);
}