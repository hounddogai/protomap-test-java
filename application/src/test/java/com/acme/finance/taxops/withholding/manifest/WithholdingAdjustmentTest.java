package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingAdjustmentTest {
    @Test
    void startsInPlanned() {
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("code-748", "label-663");
        assertEquals(WithholdingAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("code-748", "label-663");
        try {
            item.moveTo(WithholdingAdjustmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingAdjustmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("code-748", "label-663");
        item.setStatus(WithholdingAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingAdjustmentStatus.PLANNED), "move");
    }
}
