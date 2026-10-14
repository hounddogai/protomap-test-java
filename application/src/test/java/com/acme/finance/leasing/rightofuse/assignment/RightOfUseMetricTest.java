package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseMetricTest {
    @Test
    void startsInRequested() {
        RightOfUseMetric item = RightOfUseMetrics.newRightOfUseMetric("code-448", "label-669");
        assertEquals(RightOfUseMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        RightOfUseMetric item = RightOfUseMetrics.newRightOfUseMetric("code-448", "label-669");
        try {
            item.moveTo(RightOfUseMetricStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseMetricStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RightOfUseMetric item = RightOfUseMetrics.newRightOfUseMetric("code-448", "label-669");
        item.setStatus(RightOfUseMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseMetricStatus.REQUESTED), "move");
    }
}
