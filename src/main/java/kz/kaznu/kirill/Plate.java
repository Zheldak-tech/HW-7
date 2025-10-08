package kz.kaznu.kirill;

public class Plate {
    private final int maxFood;
    private int currentFood;

    public Plate(int maxFood) {
        this.maxFood = maxFood;
        this.currentFood = maxFood;
    }

    public void addFood(int amount) {
        if (amount < 0) {
            System.out.println("Нельзя добавить отрицательное количество еды!");
            return;
        }

        currentFood += amount;
        if (currentFood > maxFood) {
            currentFood = maxFood;
        }

        System.out.println("В тарелку добавили " + amount + " еды. Теперь еды: " + currentFood);
    }

    public boolean decreaseFood(int amount) {
        if (amount <= currentFood) {
            currentFood -= amount;
            return true;
        } else {
            return false;
        }
    }

    public void info() {
        System.out.println("В тарелке осталось: " + currentFood + "/" + maxFood + " еды");
    }
}

