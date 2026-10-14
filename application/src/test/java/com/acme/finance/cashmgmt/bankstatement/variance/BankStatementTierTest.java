package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementTierTest {
    @Test
    void startsInProposed() {
        BankStatementTier item = BankStatementTiers.newBankStatementTier("code-899", "title-443");
        assertEquals(BankStatementTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BankStatementTier item = BankStatementTiers.newBankStatementTier("code-899", "title-443");
        try {
            item.moveTo(BankStatementTierStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementTierStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BankStatementTier item = BankStatementTiers.newBankStatementTier("code-899", "title-443");
        item.setStatus(BankStatementTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementTierStatus.PROPOSED), "move");
    }
}
