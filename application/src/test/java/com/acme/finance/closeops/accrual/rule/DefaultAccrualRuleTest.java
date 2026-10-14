package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAccrualRuleTest {
    @Test
    void startsInProposed() {
        DefaultAccrualRule item = DefaultAccrualRules.newDefaultAccrualRule("code-273", "label-262");
        assertEquals(DefaultAccrualRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DefaultAccrualRule item = DefaultAccrualRules.newDefaultAccrualRule("code-273", "label-262");
        try {
            item.moveTo(DefaultAccrualRuleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultAccrualRuleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DefaultAccrualRule item = DefaultAccrualRules.newDefaultAccrualRule("code-273", "label-262");
        item.setStatus(DefaultAccrualRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultAccrualRuleStatus.PROPOSED), "move");
    }
}
