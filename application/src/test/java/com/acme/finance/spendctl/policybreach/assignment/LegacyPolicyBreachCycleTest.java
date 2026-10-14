package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachCycleTest {
    @Test
    void startsInPlanned() {
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("code-777", "title-776");
        assertEquals(LegacyPolicyBreachCycleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("code-777", "title-776");
        try {
            item.moveTo(LegacyPolicyBreachCycleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPolicyBreachCycleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("code-777", "title-776");
        item.setStatus(LegacyPolicyBreachCycleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPolicyBreachCycleStatus.PLANNED), "move");
    }
}
