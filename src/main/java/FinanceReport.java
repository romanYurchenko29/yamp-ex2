import java.util.Arrays;

class FinanceReport {
    private Payment[] payments;
    private String authorFullName;
    private int reportDay;
    private int reportMonth;
    private int reportYear;

    // Конструктор
    public FinanceReport(Payment[] payments, String authorFullName, int reportDay, int reportMonth, int reportYear) {
        this.payments = Arrays.copyOf(payments, payments.length);
        this.authorFullName = authorFullName;
        this.reportDay = reportDay;
        this.reportMonth = reportMonth;
        this.reportYear = reportYear;
    }

    public FinanceReport(FinanceReport other) {
        this.payments = Arrays.copyOf(other.payments, other.payments.length);
        this.authorFullName = other.authorFullName;
        this.reportDay = other.reportDay;
        this.reportMonth = other.reportMonth;
        this.reportYear = other.reportYear;
    }

    // Получить количество платежей
    public int getPaymentsCount() {
        return payments.length;
    }

    // Получить платеж по индексу (чтение)
    public Payment getPayment(int index) {
        if (index < 0 || index >= payments.length)
            throw new IndexOutOfBoundsException("Неверный индекс платежа");
        return payments[index];
    }

    // Установить платеж по индексу (запись)
    public void setPayment(int index, Payment payment) {
        if (index < 0 || index >= payments.length)
            throw new IndexOutOfBoundsException("Неверный индекс платежа");
        payments[index] = payment;
    }

    // Геттеры
    public String getAuthorFullName() { return authorFullName; }
    public int getReportDay() { return reportDay; }
    public int getReportMonth() { return reportMonth; }
    public int getReportYear() { return reportYear; }

    // toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Финансовый отчет — %s, дата: %02d.%02d.%04d\n",
                authorFullName, reportDay, reportMonth, reportYear));
        for (Payment p : payments) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}

