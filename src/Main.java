import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите количество денег: ");
        int money = in.nextInt();

        System.out.print("Введите цену одной шоколадки: ");
        int cost = in.nextInt();

        System.out.print("Введите количество оберток, нужных для обмена: ");
        int wrappersForExchange = in.nextInt();

        int total = calculateChocolates(money, cost, wrappersForExchange);
        System.out.println("Максимальное количество шоколадок: " + total);

        in.close();
    }

    public static int calculateChocolates(int money, int cost, int exchangeRate) {
        int chocolates = money / cost;      // Купленные шоколадки
        int wrappers = chocolates;          // Обертки после съеденных шоколадок

        while (wrappers >= exchangeRate) {
            int bonus = wrappers / exchangeRate;   // Новые шоколадки за обертки
            chocolates += bonus;
            wrappers = wrappers % exchangeRate + bonus; // Обновляем количество оберток
        }

        return chocolates;
    }
}
