package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementPreferenceTest {
    @Test
    void startsInProposed() {
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("code-659", "label-826");
        assertEquals(BankStatementPreferenceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("code-659", "label-826");
        try {
            item.moveTo(BankStatementPreferenceStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementPreferenceStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("code-659", "label-826");
        item.setStatus(BankStatementPreferenceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementPreferenceStatus.PROPOSED), "move");
    }
}
