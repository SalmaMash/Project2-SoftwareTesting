import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class DiscountCalculatorTest {

    DiscountCalculator calculator = new DiscountCalculator();

    @ParameterizedTest
    @CsvSource({
            "NEW,5,false,5",
            "NEW,5,true,7",
            "REGULAR,4,false,8",
            "REGULAR,12,true,15",
            "PREMIUM,3,true,12",
            "PREMIUM,20,false,15"
    })
    void testDiscount(String customerType,
                      int totalOrders,
                      boolean subscribed,
                      int expectedDiscount) {

        int result = calculator.calculateDiscount(
                customerType,
                totalOrders,
                subscribed
        );

        assertEquals(expectedDiscount, result);
    }

    @Test
    void testInvalidCase() {

        assertThrows(
                IllegalArgumentException.class,
                () -> {
                    calculator.calculateDiscount("NEW", 12, false);
                }
        );
    }
}