package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCreditLineTargetTest {
    @Test
    void startsInDraft() {
        WeightedCreditLineTarget item = WeightedCreditLineTargets.newWeightedCreditLineTarget("code-845", "label-189");
        assertEquals(WeightedCreditLineTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WeightedCreditLineTarget item = WeightedCreditLineTargets.newWeightedCreditLineTarget("code-845", "label-189");
        try {
            item.moveTo(WeightedCreditLineTargetStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedCreditLineTargetStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedCreditLineTarget item = WeightedCreditLineTargets.newWeightedCreditLineTarget("code-845", "label-189");
        item.setStatus(WeightedCreditLineTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedCreditLineTargetStatus.DRAFT), "move");
    }
}
