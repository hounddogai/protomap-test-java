package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepRuleTest {
    @Test
    void startsInPlanned() {
        SweepRule item = SweepRules.newSweepRule("code-220", "name-128");
        assertEquals(SweepRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        SweepRule item = SweepRules.newSweepRule("code-220", "name-128");
        try {
            item.moveTo(SweepRuleStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepRuleStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SweepRule item = SweepRules.newSweepRule("code-220", "name-128");
        item.setStatus(SweepRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepRuleStatus.PLANNED), "move");
    }
}
