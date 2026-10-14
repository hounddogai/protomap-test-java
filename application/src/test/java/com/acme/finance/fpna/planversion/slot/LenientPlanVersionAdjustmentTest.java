package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentTest {
    @Test
    void startsInNew() {
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("code-616", "name-141");
        assertEquals(LenientPlanVersionAdjustmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("code-616", "name-141");
        try {
            item.moveTo(LenientPlanVersionAdjustmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPlanVersionAdjustmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("code-616", "name-141");
        item.setStatus(LenientPlanVersionAdjustmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPlanVersionAdjustmentStatus.NEW), "move");
    }
}
