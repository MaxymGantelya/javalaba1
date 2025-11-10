package ua.com.laba;

// Допоміжний клас для посилань на методи
public class StringHelper {

    // Статичний метод
    public static Integer convertStringToInt(String s) {
        return Integer.parseInt(s);
    }

    // Метод екземпляра
    public String reverseString(String s) {
        return new StringBuilder(s).reverse().toString();
    }
}