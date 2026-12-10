import enums.ActionLetter;
import model.*;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();

    private final MoneyReceiver moneyReceiver;

    private final Scanner scanner = new Scanner(System.in);

    private static boolean isExit = false;

    private AppRunner() {
        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });
        moneyReceiver = selectMoneyReceiver();
    }

    public static void run() {
        AppRunner app = new AppRunner();
        while (!isExit) {
            app.startSimulation();
        }
    }

    private void startSimulation() {
        print("В автомате доступны:");
        showProducts(products);

        print("Монет на сумму: " + moneyReceiver.getAmount());

        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        allowProducts.addAll(getAllowedProducts().toArray());
        chooseAction(allowProducts);

    }

    private UniversalArray<Product> getAllowedProducts() {
        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        for (int i = 0; i < products.size(); i++) {
            if (moneyReceiver.getAmount() >= products.get(i).getPrice()) {
                allowProducts.add(products.get(i));
            }
        }
        return allowProducts;
    }


    private void chooseAction(UniversalArray<Product> products) {
        print(" a - Пополнить баланс");
        showActions(products);
        print(" h - Выйти");

        String action = fromConsole();

        if (action.isEmpty()) {
            print("Введите действие!");
            return;
        }

        action = action.substring(0, 1);

        if ("h".equalsIgnoreCase(action)) {
            isExit = true;
            return;
        }

        if ("a".equalsIgnoreCase(action)) {
            moneyReceiver.receiveMoney(scanner);
            return;
        }

        try {
            ActionLetter selectedAction =
                    ActionLetter.valueOf(action.toUpperCase());

            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getActionLetter().equals(selectedAction)) {
                    if (moneyReceiver.pay(products.get(i).getPrice())) {
                        print("Вы купили " + products.get(i).getName());
                    } else {
                        print("Недостаточно средств!");
                    }
                    return;
                }
            }

            print("Этот товар сейчас недоступен.");

        } catch (IllegalArgumentException e) {
            print("Недопустимая буква. Попробуйте еще раз.");
        }
    }


    private MoneyReceiver selectMoneyReceiver() {
        print("Выберите способ оплаты:");
        print("1 - Монеты");
        print("2 - Банковская карта");

        String choice = fromConsole();

        if ("1".equals(choice)) {
            return new CoinReceiver(100);
        } else if ("2".equals(choice)) {
            return new CardReceiver();
        } else {
            print("Неверный выбор!");
            return selectMoneyReceiver();
        }
    }

    private void showActions(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(String.format(" %s - %s", products.get(i).getActionLetter().getValue(), products.get(i).getName()));
        }
    }

    private String fromConsole() {
        return scanner.nextLine();
    }

    private void showProducts(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(products.get(i).toString());
        }
    }

    private void print(String msg) {
        System.out.println(msg);
    }
}
