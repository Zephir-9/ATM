package Test;

import Service.ATM;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class JUnitTest {
    private ATM atm;

    @BeforeEach
    public void setUp() {
        atm = new ATM();
    }
    @Test
    public void testInitialSetup() {
        assertTrue(atm.withdraw(50 * 10 + 100 * 10 + 500*10 + 1000*10 + 5000 * 10));
    }

    @Test
    public void testAddBanknots() {
        atm.addBanknotes(100, 5);
        assertTrue(atm.withdraw(100 * 15));
    }

    @Test
    public void testWithdrawExactAmount() {
        //Проверяем снятие конкретной суммы, которая доступна в банкомате
        assertTrue(atm.withdraw(1500));
    }

    @Test
    public void testWithdrawMoreThanAvailable() {
        assertFalse(atm.withdraw(100000));
    }

    @Test
    public void testWithdrawWithUnavailableDenominations() {
        // Проверяем снятие суммы, которая не может быть выдана из-за отсутствия необходимых номиналов
        //atm.withdraw(5000 * 10);
        assertTrue(atm.withdraw(5400));
    }
}
