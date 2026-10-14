package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementRollupTest {
    @Test
    void startsInNew() {
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("code-971", "label-467");
        assertEquals(BankStatementRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("code-971", "label-467");
        try {
            item.moveTo(BankStatementRollupStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementRollupStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("code-971", "label-467");
        item.setStatus(BankStatementRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementRollupStatus.NEW), "move");
    }
}
