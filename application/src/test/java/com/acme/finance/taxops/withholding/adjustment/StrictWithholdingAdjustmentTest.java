package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictWithholdingAdjustmentTest {
    @Test
    void startsInPlanned() {
        StrictWithholdingAdjustment item = StrictWithholdingAdjustments.newStrictWithholdingAdjustment("code-187", "label-84");
        assertEquals(StrictWithholdingAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        StrictWithholdingAdjustment item = StrictWithholdingAdjustments.newStrictWithholdingAdjustment("code-187", "label-84");
        try {
            item.moveTo(StrictWithholdingAdjustmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictWithholdingAdjustmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictWithholdingAdjustment item = StrictWithholdingAdjustments.newStrictWithholdingAdjustment("code-187", "label-84");
        item.setStatus(StrictWithholdingAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictWithholdingAdjustmentStatus.PLANNED), "move");
    }
}
