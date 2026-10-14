package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPeriodCloseRuleTest {
    @Test
    void startsInIdle() {
        LenientPeriodCloseRule item = LenientPeriodCloseRules.newLenientPeriodCloseRule("code-504", "name-906");
        assertEquals(LenientPeriodCloseRuleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        LenientPeriodCloseRule item = LenientPeriodCloseRules.newLenientPeriodCloseRule("code-504", "name-906");
        try {
            item.moveTo(LenientPeriodCloseRuleStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPeriodCloseRuleStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientPeriodCloseRule item = LenientPeriodCloseRules.newLenientPeriodCloseRule("code-504", "name-906");
        item.setStatus(LenientPeriodCloseRuleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPeriodCloseRuleStatus.IDLE), "move");
    }
}
