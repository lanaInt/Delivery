package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DeliveryGoods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<Address, Integer> costPerAddress = new HashMap<>();
        Address address = new Address("Россия","Москва");
        costPerAddress.put(address, 200);
        address = new Address("Россия","Пенза");
        costPerAddress.put(address, 100);
        int amountOrders = 0;
        int cost;
        while (true) {
            System.out.println("Выберите операцию:\n" +
                    "1. Новый заказ\n" +
                    "2. Выход");
            System.out.print("Ваш выбор: ");
            String select = scanner.nextLine();
            int numOperation = Integer.parseInt(select);
            if (numOperation == 2) {
                break;
            } else {
                System.out.println("Заполнение нового заказа.");
                System.out.print("Введите страну:");
                String country = scanner.nextLine();
                System.out.print("Введите город:");
                String city = scanner.nextLine();
                Address addressOrder = new Address(country,city);
                System.out.print("Введите вес (кг):");
                String selectWeight = scanner.nextLine();
                int weight = Integer.parseInt(selectWeight);

                try {
                    cost = costPerAddress.get(addressOrder);//не поняла почему программа падает, должно выдать null, если адрес не найден
                } catch (Exception e) {
                    cost = 0;
                }

                if (cost == 0) {
                    System.out.println("Доставки по этому адресу нет");
                } else {
                    int amountOrder = weight * cost;
                    System.out.println("Стоимость доставки составит: " + amountOrder + " руб.");
                    amountOrders += amountOrder;
                    System.out.println("Общая стоимость всех доставок: " + amountOrders + " руб.");
                }
            }
        }
    }
}
