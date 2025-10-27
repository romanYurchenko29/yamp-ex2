import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class PaymentTest {
    private Payment payment;

    @BeforeEach
    void setUp() {
        payment = new Payment("Иванов Иван Иванович", 12, 5, 2025, 12345);
    }

    @Test
    void testGetters() {
        assertEquals("Иванов Иван Иванович", payment.getFullName());
        assertEquals(12, payment.getDay());
        assertEquals(5, payment.getMonth());
        assertEquals(2025, payment.getYear());
        assertEquals(12345, payment.getSumInKopecks());
    }

    @Test
    void testSetters() {
        payment.setFullName("Петров Петр Петрович");
        payment.setDay(1);
        payment.setMonth(2);
        payment.setYear(2024);
        payment.setSumInKopecks(9999);

        assertEquals("Петров Петр Петрович", payment.getFullName());
        assertEquals(1, payment.getDay());
        assertEquals(2, payment.getMonth());
        assertEquals(2024, payment.getYear());
        assertEquals(9999, payment.getSumInKopecks());
    }

    @Test
    void testEqualsAndHashCode() {
        Payment p2 = new Payment("Иванов Иван Иванович", 12, 5, 2025, 12345);
        assertEquals(payment, p2);
        assertEquals(payment.hashCode(), p2.hashCode());
    }

    @Test
    void testNotEquals() {
        Payment p2 = new Payment("Петров Петр Петрович", 12, 5, 2025, 12345);
        assertNotEquals(payment, p2);
    }
}



