package loginmodule;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class VerifyUserLoginTest {

    private VerifyUserLogin instance;

    @Before
    public void setUp() {
        instance = new VerifyUserLogin();
    }

    // Test of verifyUserLoginCredentials method, of VerifyUserLogin class
    @Test
    public void testVerifyAdministratorCredentials() {
        System.out.println("verifyUserLoginCredentials - valid administrator");
        boolean expectedResult = true;
        boolean result = instance.verifyUserLoginCredentials("Administrator01", "administrator");
        assertEquals(expectedResult, result);
    }

    @Test
    public void testVerifyStudentCredentials() {
        System.out.println("verifyUserLoginCredentials - valid student");
        boolean expectedResult = true;
        boolean result = instance.verifyUserLoginCredentials("Student01", "studentpassword");
        assertEquals(expectedResult, result);
    }

    @Test
    public void testVerifyWrongPassword() {
        System.out.println("verifyUserLoginCredentials - wrong password");
        boolean expectedResult = false;
        boolean result = instance.verifyUserLoginCredentials("Administrator01", "wrongpassword");
        assertEquals(expectedResult, result);
    }

    @Test
    public void testVerifyWrongUsername() {
        System.out.println("verifyUserLoginCredentials - wrong username");
        boolean expectedResult = false;
        boolean result = instance.verifyUserLoginCredentials("Administrator02", "administrator");
        assertEquals(expectedResult, result);
    }

    @Test
    public void testVerifyMismatchedAccounts() {
        System.out.println("verifyUserLoginCredentials - mismatched accounts");
        boolean expectedResult = false;
        boolean result = instance.verifyUserLoginCredentials("Student01", "administrator");
        assertEquals(expectedResult, result);
    }

    @Test
    public void testVerifyCaseSensitive() {
        System.out.println("verifyUserLoginCredentials - case sensitive");
        boolean expectedResult = false;
        boolean result = instance.verifyUserLoginCredentials("administrator01", "Administrator");
        assertEquals(expectedResult, result);
    }

    @Test
    public void testVerifyEmptyCredentials() {
        System.out.println("verifyUserLoginCredentials - empty input");
        boolean expectedResult = false;
        boolean result = instance.verifyUserLoginCredentials("", "");
        assertEquals(expectedResult, result);
    }
}
