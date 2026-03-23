import org.example.calculator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    calculator calculator = new calculator();

    @Test
    public void additionTest() {
        int result = calculator.addition(2, 3);
        System.out.println("addition result:" + result);
        Assertions.assertEquals(5, result);
    }

    @Test
    public void multiplicationTest() {
        int result = calculator.multiplication(2, 3);
        System.out.println("multiplication result:" + result);
        Assertions.assertEquals(6, result);

    }
}