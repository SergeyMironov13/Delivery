import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<Address, Integer> costPerAddress = new HashMap<>();
        costPerAddress.put(new Address("Самара", "Россия"), 10);
        costPerAddress.put(new Address("Москва", "Россия"), 100);
        costPerAddress.put(new Address("Казань", "Россия"), 50);
        costPerAddress.put(new Address("Вашингтон", "США"), 3000);
        costPerAddress.put(new Address("Дели", "Индия"), 1300);

        Scanner scanner = new Scanner(System.in);
        int total = 0;
        Set<String> countries = new HashSet<>();

        while (true) {
            System.out.println("Заполнение нового заказа.");

            System.out.print("Введите страну:");
            String country = scanner.nextLine();
            if ("end".equals(country)) {
                break;
            }

            System.out.print("Введите город:");
            String city = scanner.nextLine();

            System.out.print("Введите вес (кг):");
            int weight = Integer.parseInt(scanner.nextLine());

            Address address = new Address(city, country);
            if (costPerAddress.containsKey(address)) {
                int price = weight * costPerAddress.get(address);
                total += price;
                countries.add(country);

                System.out.println("Стоимость доставки составит:" + price);
                System.out.println("Общая стоимость всех доставок:" + total);
                System.out.println("Количество посещенных стран:" + countries.size());

            } else {
                System.out.println("Доставки по этому адресу нет");
            }
        }
    }
}
