import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    @Test
    public void testBalanceIsEmpty() {
        Account account = new Account("firstName", "lastName",  "pin",  0, 1);
        assertEquals(0, account.getBalance("pin"));
    }

    @Test
    public void testDeposit100andTheAccountBalanceIs100() {
        Account account = new Account("firstName", "lastName",  "pin",  0, 1);
        account.deposit(100);
        assertEquals(100, account.getBalance("pin"));
    }

    @Test
    public void testDeposit100andThrowsInvalidAmountException() {
        Account account = new Account("firstName", "lastName",  "pin",  0, 1);
        assertThrows(InvalidAmountException.class, () -> account.deposit(-100));
    }

    @Test
    public void testDeposit200andTheAccountBalanceIs200AndWidthdraw100AndAccountBalanceIs100() {
        Account account = new Account("firstName", "lastName",  "pin",  0, 1);
        account.deposit(200);
        assertEquals(200, account.getBalance("pin"));
        account.withdraw(100, "pin");
        assertEquals(100, account.getBalance("pin"));

    }

    @Test
    public void testIncorrectandThrowsInvalidPintException() {
        Account account = new Account("firstName", "lastName",  "pin",  0, 1);
        account.deposit(200);
        assertThrows(InvalidPinException.class, () -> account.withdraw(100, ""));
    }



    @Test
    public void testDeposit200andWithdraw300ThrowsInvalidAmountException() {
        Account account = new Account("firstName", "lastName",  "pin",  0, 1);
        account.deposit(200);
        assertThrows(ThiefExceptions.class, () -> account.withdraw(300, "pin"));
    }



}
