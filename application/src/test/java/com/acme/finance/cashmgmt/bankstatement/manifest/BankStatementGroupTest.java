package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementGroupTest {
    @Test
    void startsInNew() {
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("code-607", "label-991");
        assertEquals(BankStatementGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("code-607", "label-991");
        try {
            item.moveTo(BankStatementGroupStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementGroupStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("code-607", "label-991");
        item.setStatus(BankStatementGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementGroupStatus.NEW), "move");
    }
}
