package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanMetricTest {
    @Test
    void startsInProposed() {
        PendingHeadcountPlanMetric item = PendingHeadcountPlanMetrics.newPendingHeadcountPlanMetric("code-280", "name-986");
        assertEquals(PendingHeadcountPlanMetricStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        PendingHeadcountPlanMetric item = PendingHeadcountPlanMetrics.newPendingHeadcountPlanMetric("code-280", "name-986");
        try {
            item.moveTo(PendingHeadcountPlanMetricStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingHeadcountPlanMetricStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingHeadcountPlanMetric item = PendingHeadcountPlanMetrics.newPendingHeadcountPlanMetric("code-280", "name-986");
        item.setStatus(PendingHeadcountPlanMetricStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingHeadcountPlanMetricStatus.PROPOSED), "move");
    }
}
