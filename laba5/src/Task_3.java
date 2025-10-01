import java.util.Scanner;

public class Task_3 {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Укажите сумму пополнения: ");
        bankAccount.setMoneyAmount(scanner.nextLong());
        System.out.println("Количество денег на счету - " + bankAccount.getMoneyAmount() + " р.");
        bankAccount.withdrawAll();
        System.out.print("Количество денег на счету - " + bankAccount.getMoneyAmount() + " р.");
    }
}
