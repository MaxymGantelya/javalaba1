package ua.com.laba;

// Завдання 1: Власний функціональний інтерфейс
@FunctionalInterface
public interface MyGenericInterface<T, R> {

    R execute(T input);

    // Метод за замовчуванням
    default void printInput(T input) {
        System.out.println("Вхідні дані: " + input.toString());
    }

    // Статичний метод
    static <V> void logInfo(V value) {
        System.out.println("[LOG] Значення: " + value.toString());
    }
}