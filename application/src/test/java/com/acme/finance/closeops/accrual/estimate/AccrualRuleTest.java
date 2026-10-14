package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualRuleTest {
    @Test
    void startsInPlanned() {
        AccrualRule item = AccrualRules.newAccrualRule("code-53", "name-479");
        assertEquals(AccrualRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AccrualRule item = AccrualRules.newAccrualRule("code-53", "name-479");
        try {
            item.moveTo(AccrualRuleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualRuleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AccrualRule item = AccrualRules.newAccrualRule("code-53", "name-479");
        item.setStatus(AccrualRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualRuleStatus.PLANNED), "move");
    }
}
