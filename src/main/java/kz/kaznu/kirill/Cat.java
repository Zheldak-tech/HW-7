package kz.kaznu.kirill;

public class Cat {
    private String name;
    private int appetite;   // сколько ест за раз
    private boolean isFull; // сытость

    public Cat(String name, int appetite) {
        this.name = name;
        this.appetite = appetite;
        this.isFull = false; // по умолчанию кот голодный
    }

    public void eat(Plate plate) {
        if (isFull) {
            System.out.println(name + " уже сыт и не хочет есть.");
            return;
        }

        // кот пытается съесть
        boolean success = plate.decreaseFood(appetite);
        if (success) {
            isFull = true;
            System.out.println(name + " поел и теперь сыт!");
        } else {
            System.out.println(name + " хотел поесть, но еды не хватило!");
        }
    }

    public void info() {
        System.out.println("Кот " + name + " — " + (isFull ? "сыт" : "голоден"));
    }
}
