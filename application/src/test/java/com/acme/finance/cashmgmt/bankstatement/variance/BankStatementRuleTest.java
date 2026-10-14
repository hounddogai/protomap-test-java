package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementRuleTest {
    @Test
    void startsInProposed() {
        BankStatementRule item = BankStatementRules.newBankStatementRule("code-241", "label-237");
        assertEquals(BankStatementRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        BankStatementRule item = BankStatementRules.newBankStatementRule("code-241", "label-237");
        try {
            item.moveTo(BankStatementRuleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementRuleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BankStatementRule item = BankStatementRules.newBankStatementRule("code-241", "label-237");
        item.setStatus(BankStatementRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementRuleStatus.PROPOSED), "move");
    }
}
