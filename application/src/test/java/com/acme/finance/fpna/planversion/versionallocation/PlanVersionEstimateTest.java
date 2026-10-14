package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionEstimateTest {
    @Test
    void startsInOpen() {
        PlanVersionEstimate item = PlanVersionEstimates.newPlanVersionEstimate("code-154", "label-465");
        assertEquals(PlanVersionEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PlanVersionEstimate item = PlanVersionEstimates.newPlanVersionEstimate("code-154", "label-465");
        try {
            item.moveTo(PlanVersionEstimateStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionEstimateStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PlanVersionEstimate item = PlanVersionEstimates.newPlanVersionEstimate("code-154", "label-465");
        item.setStatus(PlanVersionEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionEstimateStatus.OPEN), "move");
    }
}
