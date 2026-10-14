package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseMetricTest {
    @Test
    void startsInDraft() {
        LeaseMetric item = LeaseMetrics.newLeaseMetric("code-517", "title-382");
        assertEquals(LeaseMetricStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LeaseMetric item = LeaseMetrics.newLeaseMetric("code-517", "title-382");
        try {
            item.moveTo(LeaseMetricStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseMetricStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LeaseMetric item = LeaseMetrics.newLeaseMetric("code-517", "title-382");
        item.setStatus(LeaseMetricStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseMetricStatus.DRAFT), "move");
    }
}
