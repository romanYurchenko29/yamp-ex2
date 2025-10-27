import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FinanceReportTest {
    private Payment[] payments;
    private FinanceReport report;

    @BeforeEach
    void setUp() {
        payments = new Payment[] {
                new Payment("Иванов Иван", 1, 1, 2025, 10000),
                new Payment("Петров Петр", 2, 1, 2025, 20000)
        };
        report = new FinanceReport(payments, "Сидоров С.С.", 10, 2, 2023);
    }

    @Test
    void testGetPaymentsCount() {
        assertEquals(2, report.getPaymentsCount());
    }

    @Test
    void testGetPayment() {
        Payment p = report.getPayment(0);
        assertEquals("Иванов Иван", p.getFullName());
        assertEquals(10000, p.getSumInKopecks());
    }

    @Test
    void testSetPayment() {
        Payment newPayment = new Payment("Новый Человек", 5, 5, 2025, 55555);
        report.setPayment(1, newPayment);
        assertEquals(newPayment, report.getPayment(1));
    }

    @Test
    void testSetPaymentInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> report.setPayment(-1, payments[0]));
        assertThrows(IndexOutOfBoundsException.class, () -> report.setPayment(5, payments[0]));
    }

    @Test
    void testGetPaymentInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> report.getPayment(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> report.getPayment(10));
    }

    @Test
    void testAuthorAndDateFields() {
        assertEquals("Сидоров С.С.", report.getAuthorFullName());
        assertEquals(10, report.getReportDay());
        assertEquals(2, report.getReportMonth());
        assertEquals(2023, report.getReportYear());
    }
}