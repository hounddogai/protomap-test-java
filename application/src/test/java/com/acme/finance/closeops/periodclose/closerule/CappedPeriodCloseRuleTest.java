package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPeriodCloseRuleTest {
    @Test
    void startsInProposed() {
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("code-658", "label-725");
        assertEquals(CappedPeriodCloseRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("code-658", "label-725");
        try {
            item.moveTo(CappedPeriodCloseRuleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPeriodCloseRuleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("code-658", "label-725");
        item.setStatus(CappedPeriodCloseRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPeriodCloseRuleStatus.PROPOSED), "move");
    }
}
