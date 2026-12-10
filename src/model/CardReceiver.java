package model;

import java.util.Scanner;

public class CardReceiver implements MoneyReceiver {

    private int amount;

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void receiveMoney(Scanner scanner) {
        System.out.println("Введите номер карты:");
        String cardNumber = scanner.nextLine();

        System.out.println("Введите одноразовый пароль:");
        String password = scanner.nextLine();

        if (cardNumber.length() == 16 && password.length() == 6) {
            System.out.println("Введите сумму пополнения:");
            int sum = scanner.nextInt();
            scanner.nextLine();

            if (sum > 0) {
                amount += sum;
                System.out.println("Оплата прошла успешно!");
            } else {
                System.out.println("Некорректная сумма!");
            }
        } else {
            System.out.println("Ошибка банковской авторизации!");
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
