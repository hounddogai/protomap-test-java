package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralMetricTest {
    @Test
    void startsInPlanned() {
        DeferralMetric item = DeferralMetrics.newDeferralMetric("code-506", "title-171");
        assertEquals(DeferralMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DeferralMetric item = DeferralMetrics.newDeferralMetric("code-506", "title-171");
        try {
            item.moveTo(DeferralMetricStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralMetricStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DeferralMetric item = DeferralMetrics.newDeferralMetric("code-506", "title-171");
        item.setStatus(DeferralMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralMetricStatus.PLANNED), "move");
    }
}
