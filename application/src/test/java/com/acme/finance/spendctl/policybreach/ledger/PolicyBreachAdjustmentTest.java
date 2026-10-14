package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAdjustmentTest {
    @Test
    void startsInPlanned() {
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("code-839", "name-20");
        assertEquals(PolicyBreachAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("code-839", "name-20");
        try {
            item.moveTo(PolicyBreachAdjustmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachAdjustmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("code-839", "name-20");
        item.setStatus(PolicyBreachAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachAdjustmentStatus.PLANNED), "move");
    }
}
