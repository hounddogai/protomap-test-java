package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementTargetTest {
    @Test
    void startsInCreated() {
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("code-286", "name-318");
        assertEquals(BankStatementTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("code-286", "name-318");
        try {
            item.moveTo(BankStatementTargetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementTargetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("code-286", "name-318");
        item.setStatus(BankStatementTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementTargetStatus.CREATED), "move");
    }
}
