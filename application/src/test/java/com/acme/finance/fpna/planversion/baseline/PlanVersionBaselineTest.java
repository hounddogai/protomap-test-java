package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionBaselineTest {
    @Test
    void startsInDraft() {
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("code-224", "label-309");
        assertEquals(PlanVersionBaselineStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("code-224", "label-309");
        try {
            item.moveTo(PlanVersionBaselineStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionBaselineStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("code-224", "label-309");
        item.setStatus(PlanVersionBaselineStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionBaselineStatus.DRAFT), "move");
    }
}
