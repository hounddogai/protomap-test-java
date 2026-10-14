package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVarianceBudgetTest {
    @Test
    void startsInProposed() {
        ManualVarianceBudget item = ManualVarianceBudgets.newManualVarianceBudget("code-143", "label-367");
        assertEquals(ManualVarianceBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ManualVarianceBudget item = ManualVarianceBudgets.newManualVarianceBudget("code-143", "label-367");
        try {
            item.moveTo(ManualVarianceBudgetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualVarianceBudgetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualVarianceBudget item = ManualVarianceBudgets.newManualVarianceBudget("code-143", "label-367");
        item.setStatus(ManualVarianceBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualVarianceBudgetStatus.PROPOSED), "move");
    }
}
