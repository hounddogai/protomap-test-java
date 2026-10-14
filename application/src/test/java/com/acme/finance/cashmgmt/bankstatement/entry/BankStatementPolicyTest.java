package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementPolicyTest {
    @Test
    void startsInRequested() {
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("code-828", "name-621");
        assertEquals(BankStatementPolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("code-828", "name-621");
        try {
            item.moveTo(BankStatementPolicyStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementPolicyStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("code-828", "name-621");
        item.setStatus(BankStatementPolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementPolicyStatus.REQUESTED), "move");
    }
}
