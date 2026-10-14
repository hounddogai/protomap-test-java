package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachAdjustmentTest {
    @Test
    void startsInCreated() {
        ManualPolicyBreachAdjustment item = ManualPolicyBreachAdjustments.newManualPolicyBreachAdjustment("code-885", "label-82");
        assertEquals(ManualPolicyBreachAdjustmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ManualPolicyBreachAdjustment item = ManualPolicyBreachAdjustments.newManualPolicyBreachAdjustment("code-885", "label-82");
        try {
            item.moveTo(ManualPolicyBreachAdjustmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPolicyBreachAdjustmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualPolicyBreachAdjustment item = ManualPolicyBreachAdjustments.newManualPolicyBreachAdjustment("code-885", "label-82");
        item.setStatus(ManualPolicyBreachAdjustmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPolicyBreachAdjustmentStatus.CREATED), "move");
    }
}
