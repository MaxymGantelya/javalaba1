package ua.com.laba;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class App {

    public static void main(String[] args) {
        System.out.println("--- Завдання 2: Демонстрація інтерфейсу ---");
        demonstrateInterface();

        System.out.println("\n--- Завдання 3: Конвеєр обробки ---");
        runProcessingPipeline();

        System.out.println("\n--- Завдання 4: Композиція функцій ---");
        demonstrateComposition();

        System.out.println("\n--- Завдання 6: Порівняння продуктивності ---");
        runPerformanceTest();
    }

    // Завдання 2: Демонстрація інтерфейсу
    public static void demonstrateInterface() {
        // 1. Лямбда-вираз
        MyGenericInterface<String, Integer> viaLambda = (s) -> s.length();
        System.out.println("Лямбда (довжина 'Java'): " + viaLambda.execute("Java"));

        // 2. Посилання на статичний метод
        MyGenericInterface<String, Integer> viaStaticMethodRef = StringHelper::convertStringToInt;
        System.out.println("Static Ref ('123' + 10): " + (viaStaticMethodRef.execute("123") + 10));

        // 3. Посилання на метод екземпляра
        StringHelper helper = new StringHelper();
        MyGenericInterface<String, String> viaInstanceMethodRef = helper::reverseString;
        System.out.println("Instance Ref ('abcde'): " + viaInstanceMethodRef.execute("abcde"));

        // 4. Виклик default та static методів
        viaLambda.printInput("Тест default методу");
        MyGenericInterface.logInfo("Тест static методу");
    }

    // Завдання 3: Конвеєр обробки (Фільтрація > Перетворення > Агрегування)
    public static List<Integer> runProcessingPipeline() {
        List<String> data = Arrays.asList("яблуко", "10", "груша", "25", "слива", "5", "100");

        Predicate<String> isNumeric = (s) -> {
            try {
                Integer.parseInt(s);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        };

        Function<String, Integer> transform = (s) -> Integer.parseInt(s) * 2;
        
        List<Integer> results = data.stream()
                .filter(isNumeric)
                .map(transform)
                .collect(Collectors.toList());
        
        Consumer<Integer> printResult = (num) -> System.out.println("Результат обробки: " + num);
        results.forEach(printResult);

        return results; // Повертаємо для тестування
    }

    // Завдання 4: Композиція функцій
    public static void demonstrateComposition() {
        Function<Integer, Integer> addFive = x -> x + 5;
        Function<Integer, Integer> multiplyByTwo = x -> x * 2;

        // 1. andThen (addFive -> multiplyByTwo)
        Function<Integer, Integer> addThenMultiply = addFive.andThen(multiplyByTwo);
        int result1 = addThenMultiply.apply(10);
        System.out.println("andThen (10+5)*2: " + result1); // 30

        // 2. compose (multiplyByTwo -> addFive)
        Function<Integer, Integer> multiplyThenAdd = addFive.compose(multiplyByTwo);
        int result2 = multiplyThenAdd.apply(10);
        System.out.println("compose (10*2)+5: " + result2); // 25
    }

    // Завдання 6: Порівняння продуктивності
    public static void runPerformanceTest() {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            numbers.add(i);
        }

        // 1. Класичний цикл for-each
        long startLoop = System.nanoTime();
        long sumLoop = 0;
        for (Integer num : numbers) {
            if (num % 2 == 0) { 
                int transformed = num * 3; 
                sumLoop += transformed; 
            }
        }
        long endLoop = System.nanoTime();
        System.out.println("For Loop: Сума = " + sumLoop + ". Час = " + (endLoop - startLoop) + " нс");

        // 2. Stream API
        long startStream = System.nanoTime();
        long sumStream = numbers.stream()
                .filter(n -> n % 2 == 0) 
                .mapToLong(n -> n * 3) 
                .sum(); 
        long endStream = System.nanoTime();
        System.out.println("Stream API: Сума = " + sumStream + ". Час = " + (endStream - startStream) + " нс");
    }
}