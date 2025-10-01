public class BankAccount {
    private long moneyAmount;

    public void setMoneyAmount(long moneyReceived) {
        moneyAmount = moneyReceived;
    }

    public long getMoneyAmount() {
        return moneyAmount;
    }

    public void withdrawAll() {
        System.out.println("Со счёта снято " + moneyAmount + " р.");
        moneyAmount = 0;
    }
}
