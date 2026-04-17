import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] products = {"Хлеб", "Яблоки", "Молоко"};
        int[] prices = {100, 200, 300};
        int[] packs = new int[3];
        int sumProducts = 0;
        int uCount = 1;

        System.out.println("Для выхода введите end. ");
        System.out.println("Список возможных товаров для покупки:");

        for (int i = 0; i < products.length; i++) {

            System.out.println(uCount + ". " + products[i] + ", цена за штуку - " + prices[i]);
            uCount++;
        }

        while (true) {
            System.out.print("Введите номер продукта и количество упаковок через пробел: ");

            String input = scanner.nextLine();
            if ("end".equals(input)) {
                System.out.println("Ваша корзина: ");
                System.out.println("Ваша корзина: " + products[0] + " " + packs[0] +
                        " шт " + prices[0] + " руб/шт " + prices[0] * packs[0] + " в сумме");
                System.out.println("Ваша корзина: " + products[1] + " " + packs[1] +
                        " шт " + prices[1] + " руб/шт " + prices[1] * packs[1] + " в сумме");
                System.out.println("Ваша корзина: " + products[2] + " " + packs[2] +
                        " шт " + prices[2] + " руб/шт " + prices[2] * packs[2] + " в сумме");
                System.out.println("Итого: " + sumProducts);
                break;
            }

            String[] parts = input.split(" ");

            int numProduct = Integer.parseInt(parts[0]) - 1;
            int countPacks = Integer.parseInt(parts[1]);
            packs[numProduct] = countPacks;
            sumProducts += packs[numProduct] * prices[numProduct];

        }


    }
}