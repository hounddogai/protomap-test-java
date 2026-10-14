package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLeaseMetricTest {
    @Test
    void startsInRequested() {
        RollingLeaseMetric item = RollingLeaseMetrics.newRollingLeaseMetric("code-872", "title-120");
        assertEquals(RollingLeaseMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        RollingLeaseMetric item = RollingLeaseMetrics.newRollingLeaseMetric("code-872", "title-120");
        try {
            item.moveTo(RollingLeaseMetricStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingLeaseMetricStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingLeaseMetric item = RollingLeaseMetrics.newRollingLeaseMetric("code-872", "title-120");
        item.setStatus(RollingLeaseMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingLeaseMetricStatus.REQUESTED), "move");
    }
}
