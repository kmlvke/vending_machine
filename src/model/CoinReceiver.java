package model;

import java.util.Scanner;

public class CoinReceiver implements MoneyReceiver {

    private int amount;

    public CoinReceiver(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void receiveMoney(Scanner scanner) {
        System.out.println("Введите номинал монеты (10, 20, 50). Для завершения введите 0:");

        while (true) {
            int coin = scanner.nextInt();

            if (coin == 0) {
                break;
            }

            if (coin == 10 || coin == 20 || coin == 50) {
                amount += coin;
                System.out.println("Баланс: " + amount);
            } else {
                System.out.println("Недопустимый номинал монеты!");
            }
        }
    }

    @Override
    public boolean pay(int price) {
        if (amount >= price) {
            amount -= price;
            return true;
        }

        return false;
    }
}
