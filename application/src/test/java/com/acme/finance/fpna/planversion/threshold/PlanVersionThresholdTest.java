package com.acme.finance.fpna.planversion.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionThresholdTest {
    @Test
    void startsInDraft() {
        PlanVersionThreshold item = PlanVersionThresholds.newPlanVersionThreshold("code-309", "name-295");
        assertEquals(PlanVersionThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PlanVersionThreshold item = PlanVersionThresholds.newPlanVersionThreshold("code-309", "name-295");
        try {
            item.moveTo(PlanVersionThresholdStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionThresholdStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PlanVersionThreshold item = PlanVersionThresholds.newPlanVersionThreshold("code-309", "name-295");
        item.setStatus(PlanVersionThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionThresholdStatus.DRAFT), "move");
    }
}
