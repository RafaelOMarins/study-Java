//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
import entities.cont;

void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter account number: ");
        int number = scanner.nextInt();
        System.out.println("Enter account host: ");
        String name = scanner.nextLine();
        System.out.println("Is there initial deposit in the account? ");
        char decision = scanner.next().charAt(0);

        if (decision == 'y') {

        }
}
