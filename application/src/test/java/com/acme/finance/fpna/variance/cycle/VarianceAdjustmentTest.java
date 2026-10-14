package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceAdjustmentTest {
    @Test
    void startsInDraft() {
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("code-849", "title-164");
        assertEquals(VarianceAdjustmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("code-849", "title-164");
        try {
            item.moveTo(VarianceAdjustmentStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceAdjustmentStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("code-849", "title-164");
        item.setStatus(VarianceAdjustmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceAdjustmentStatus.DRAFT), "move");
    }
}
