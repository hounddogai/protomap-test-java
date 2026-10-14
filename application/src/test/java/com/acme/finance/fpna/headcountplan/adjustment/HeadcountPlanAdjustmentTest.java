package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanAdjustmentTest {
    @Test
    void startsInIdle() {
        HeadcountPlanAdjustment item = HeadcountPlanAdjustments.newHeadcountPlanAdjustment("code-141", "title-718");
        assertEquals(HeadcountPlanAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        HeadcountPlanAdjustment item = HeadcountPlanAdjustments.newHeadcountPlanAdjustment("code-141", "title-718");
        try {
            item.moveTo(HeadcountPlanAdjustmentStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanAdjustmentStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        HeadcountPlanAdjustment item = HeadcountPlanAdjustments.newHeadcountPlanAdjustment("code-141", "title-718");
        item.setStatus(HeadcountPlanAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanAdjustmentStatus.IDLE), "move");
    }
}
