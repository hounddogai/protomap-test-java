package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachAdjustmentTest {
    @Test
    void startsInDraft() {
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("code-309", "label-383");
        assertEquals(CappedPolicyBreachAdjustmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("code-309", "label-383");
        try {
            item.moveTo(CappedPolicyBreachAdjustmentStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPolicyBreachAdjustmentStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("code-309", "label-383");
        item.setStatus(CappedPolicyBreachAdjustmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPolicyBreachAdjustmentStatus.DRAFT), "move");
    }
}
