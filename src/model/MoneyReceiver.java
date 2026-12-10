package model;

import java.util.Scanner;

public interface MoneyReceiver {

    int getAmount();

    void receiveMoney(Scanner scanner);

    boolean pay(int amount);
}
