package Service;

import java.util.Scanner;

public class InputATM {
    ATM atm = new ATM();

    public void enterATM() {
        Scanner input = new Scanner(System.in);

        System.out.println("1 - Снять наличные, 2 - Выход");
        int preInput = input.nextInt();
        switch (preInput) {
            case 1:
                System.out.print("Какую сумму вы хотите снять?: ");
                int amount = input.nextInt();
                atm.withdraw(amount);
                break;
            case 2:
                break;
            default:
                System.out.flush();
                System.out.println("Повторите ввод");
                enterATM();
        }
    }
}
