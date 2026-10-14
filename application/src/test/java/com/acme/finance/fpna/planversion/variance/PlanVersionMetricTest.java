package com.acme.finance.fpna.planversion.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionMetricTest {
    @Test
    void startsInRequested() {
        PlanVersionMetric item = PlanVersionMetrics.newPlanVersionMetric("code-48", "label-311");
        assertEquals(PlanVersionMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PlanVersionMetric item = PlanVersionMetrics.newPlanVersionMetric("code-48", "label-311");
        try {
            item.moveTo(PlanVersionMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PlanVersionMetric item = PlanVersionMetrics.newPlanVersionMetric("code-48", "label-311");
        item.setStatus(PlanVersionMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionMetricStatus.REQUESTED), "move");
    }
}
