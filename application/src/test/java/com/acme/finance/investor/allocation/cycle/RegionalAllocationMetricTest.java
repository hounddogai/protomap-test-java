package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationMetricTest {
    @Test
    void startsInRequested() {
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("code-738", "title-418");
        assertEquals(RegionalAllocationMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("code-738", "title-418");
        try {
            item.moveTo(RegionalAllocationMetricStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAllocationMetricStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("code-738", "title-418");
        item.setStatus(RegionalAllocationMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAllocationMetricStatus.REQUESTED), "move");
    }
}
