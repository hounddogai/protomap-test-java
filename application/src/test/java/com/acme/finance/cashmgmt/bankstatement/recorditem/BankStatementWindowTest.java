package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementWindowTest {
    @Test
    void startsInNew() {
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("code-767", "name-232");
        assertEquals(BankStatementWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("code-767", "name-232");
        try {
            item.moveTo(BankStatementWindowStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementWindowStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("code-767", "name-232");
        item.setStatus(BankStatementWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementWindowStatus.NEW), "move");
    }
}
