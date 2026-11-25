package it.unibo.bank.impl;

import it.unibo.bank.api.AccountHolder;
import it.unibo.bank.api.BankAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.junit.jupiter.api.Assertions.fail;

/**
 * Test class for the {@link StrictBankAccount} class.
 */
class TestStrictBankAccount {
    private static final int AMOUNT = 100;
    // public static final double TRANSACTION_FEE = 0.1;
    // public static final double MANAGEMENT_FEE = 5;

    // Create a new AccountHolder and a StrictBankAccount for it each time tests are
    // executed.
    private AccountHolder mRossi;
    private BankAccount bankAccount;

    /**
     * Prepare the tests.
     */
    @BeforeEach
    public void setUp() {
        this.mRossi = new AccountHolder("Mario", "Rossi", 1);
        this.bankAccount = new StrictBankAccount(mRossi, 0.0);
    }

    /**
     * Test the initial state of the StrictBankAccount.
     */
    @Test
    public void testInitialization() {
        assertEquals(this.mRossi, this.bankAccount.getAccountHolder());
        assertEquals(0, this.bankAccount.getBalance());
        assertEquals(0, this.bankAccount.getTransactionsCount());
    }

    /**
     * Perform a deposit of 100€, compute the management fees, and check that the
     * balance is correctly reduced.
     */
    @Test
    public void testManagementFees() {
        this.bankAccount.deposit(this.mRossi.getUserID(), AMOUNT);
        assertEquals(1, this.bankAccount.getTransactionsCount());
        double balance = this.bankAccount.getBalance() - (StrictBankAccount.MANAGEMENT_FEE
                + this.bankAccount.getTransactionsCount() * StrictBankAccount.TRANSACTION_FEE);
        this.bankAccount.chargeManagementFees(this.mRossi.getUserID());
        assertEquals(balance, this.bankAccount.getBalance());
        assertEquals(0, this.bankAccount.getTransactionsCount());
    }

    /**
     * Test that withdrawing a negative amount causes a failure.
     */
    @Test
    public void testNegativeWithdraw() {
        assertThrows(IllegalArgumentException.class, () -> {
            this.bankAccount.withdraw(this.mRossi.getUserID(), -AMOUNT);
        });
        // try {
        // this.bankAccount.withdraw(1, -50);
        // fail("ERROR********************************\n" + "Trying to withdraw a
        // negative amount!\n"
        // + "*************************************");
        // } catch (IllegalArgumentException exception) {

        // }
    }

    /**
     * Test that withdrawing more money than it is in the account is not allowed.
     */
    @Test
    public void testWithdrawingTooMuch() {
        assertThrows(IllegalArgumentException.class, () -> {
            this.bankAccount.withdraw(this.mRossi.getUserID(), this.bankAccount.getBalance() + 1);
        });
        // try {
        // this.bankAccount.withdraw(1, this.bankAccount.getBalance() + 1);
        // fail("ERROR********************************\n" + "Trying to withdraw a
        // negative amount!\n"
        // + "*************************************");
        // } catch (IllegalArgumentException exception) {
        // }
    }
}
