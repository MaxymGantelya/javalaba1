package ua.com.laba;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.function.Function;

// Завдання 5: Модульні тести
public class AppTest {

    @Test
    @DisplayName("Тест 1: Власний інтерфейс (Лямбда)")
    void testCustomInterfaceLambda() {
        MyGenericInterface<String, Integer> viaLambda = (s) -> s.length();
        assertEquals(4, viaLambda.execute("Java"));
    }

    @Test
    @DisplayName("Тест 2: Власний інтерфейс (Static Ref)")
    void testCustomInterfaceStaticRef() {
        MyGenericInterface<String, Integer> viaStaticMethodRef = StringHelper::convertStringToInt;
        assertEquals(123, viaStaticMethodRef.execute("123"));
    }

    @Test
    @DisplayName("Тест 3: Конвеєр обробки (Pipeline)")
    void testProcessingPipeline() {
        List<Integer> expected = List.of(20, 50, 10, 200); // 10*2, 25*2, 5*2, 100*2
        List<Integer> actual = App.runProcessingPipeline();
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Тест 4: Композиція (andThen)")
    void testCompositionAndThen() {
        Function<Integer, Integer> addFive = x -> x + 5;
        Function<Integer, Integer> multiplyByTwo = x -> x * 2;
        Function<Integer, Integer> addThenMultiply = addFive.andThen(multiplyByTwo);
        assertEquals(30, addThenMultiply.apply(10)); // (10 + 5) * 2 = 30
    }

    @Test
    @DisplayName("Тест 5: Композиція (compose)")
    void testCompositionCompose() {
        Function<Integer, Integer> addFive = x -> x + 5;
        Function<Integer, Integer> multiplyByTwo = x -> x * 2;
        Function<Integer, Integer> multiplyThenAdd = addFive.compose(multiplyByTwo);
        assertEquals(25, multiplyThenAdd.apply(10)); // (10 * 2) + 5 = 25
    }
}