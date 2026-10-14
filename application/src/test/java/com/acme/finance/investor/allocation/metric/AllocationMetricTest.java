package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationMetricTest {
    @Test
    void startsInProposed() {
        AllocationMetric item = AllocationMetrics.newAllocationMetric("code-614", "name-991");
        assertEquals(AllocationMetricStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AllocationMetric item = AllocationMetrics.newAllocationMetric("code-614", "name-991");
        try {
            item.moveTo(AllocationMetricStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationMetricStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AllocationMetric item = AllocationMetrics.newAllocationMetric("code-614", "name-991");
        item.setStatus(AllocationMetricStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationMetricStatus.PROPOSED), "move");
    }
}
