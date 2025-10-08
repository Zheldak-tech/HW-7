package kz.kaznu.kirill;

public class MainApp {
    public static void main(String[] args) {
        Plate plate = new Plate(50);

        Cat[] cats = {
                new Cat("Барсик", 15),
                new Cat("Мурзик", 20),
                new Cat("Том", 10),
                new Cat("Снежок", 25)
        };

        for (Cat cat : cats) {
            cat.eat(plate);
        }

        System.out.println("\nСостояние котов:");
        for (Cat cat : cats) {
            cat.info();
        }

        System.out.println();
        plate.info();

        System.out.println("\nДобавляем еды...");
        plate.addFood(30);

        System.out.println("\nКоты снова пытаются поесть:");
        for (Cat cat : cats) {
            cat.eat(plate);
        }

        System.out.println("\nИтоговое состояние:");
        for (Cat cat : cats) {
            cat.info();
        }
        plate.info();
    }
}
