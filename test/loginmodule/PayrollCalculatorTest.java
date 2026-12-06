package loginmodule;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PayrollCalculatorTest {

    private PayrollCalculator instance;

    @Before
    public void setUp() {
        instance = new PayrollCalculator();
    }

    // Test of getTotalSalary method, of PayrollCalculator class
    @Test
    public void testGetTotalSalaryRegularOnly() {
        System.out.println("getTotalSalary - regular hours only");
        double expectedResult = 800.0;
        double result = instance.getTotalSalary(100.0, 8.0, 0.0);
        assertEquals(expectedResult, result, 0.0);
    }

    @Test
    public void testGetTotalSalaryWithOvertime() {
        System.out.println("getTotalSalary - with overtime");
        double expectedResult = 1100.0; // 800 + (150 * 2)
        double result = instance.getTotalSalary(100.0, 8.0, 2.0);
        assertEquals(expectedResult, result, 0.0);
    }

    @Test
    public void testGetTotalSalaryOvertimeOnly() {
        System.out.println("getTotalSalary - overtime only");
        double expectedResult = 600.0; // 150 * 4
        double result = instance.getTotalSalary(100.0, 0.0, 4.0);
        assertEquals(expectedResult, result, 0.0);
    }

    @Test
    public void testGetTotalSalaryDecimalRate() {
        System.out.println("getTotalSalary - decimal rate");
        double expectedResult = 5961.25; // 5020 + (188.25 * 5)
        double result = instance.getTotalSalary(125.50, 40.0, 5.0);
        assertEquals(expectedResult, result, 0.0);
    }

    @Test
    public void testGetTotalSalaryZeroValues() {
        System.out.println("getTotalSalary - zero values");
        assertEquals(0.0, instance.getTotalSalary(0.0, 0.0, 0.0), 0.0);
        assertEquals(0.0, instance.getTotalSalary(0.0, 8.0, 2.0), 0.0);
        assertEquals(0.0, instance.getTotalSalary(100.0, 0.0, 0.0), 0.0);
    }

    // Test of getRegularPay method, of PayrollCalculator class
    @Test
    public void testGetRegularPay() {
        System.out.println("getRegularPay");
        instance.getTotalSalary(100.0, 8.0, 2.0);
        double expectedResult = 800.0;
        double result = instance.getRegularPay();
        assertEquals(expectedResult, result, 0.0);
    }

    // Test of getOverTimePay method, of PayrollCalculator class
    @Test
    public void testGetOverTimePay() {
        System.out.println("getOverTimePay");
        instance.getTotalSalary(100.0, 8.0, 2.0);
        double expectedResult = 300.0;
        double result = instance.getOverTimePay();
        assertEquals(expectedResult, result, 0.0);
    }

    @Test
    public void testPayBeforeComputation() {
        System.out.println("regular and overtime pay before computation");
        assertEquals(0.0, instance.getRegularPay(), 0.0);
        assertEquals(0.0, instance.getOverTimePay(), 0.0);
    }

    @Test
    public void testPartsEqualTotal() {
        System.out.println("regular pay + overtime pay = total salary");
        double total = instance.getTotalSalary(125.50, 40.0, 5.0);
        assertEquals(total, instance.getRegularPay() + instance.getOverTimePay(), 0.0);
    }
}
