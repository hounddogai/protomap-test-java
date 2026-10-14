package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCollateralMetricTest {
    @Test
    void startsInRequested() {
        PendingCollateralMetric item = PendingCollateralMetrics.newPendingCollateralMetric("code-80", "title-882");
        assertEquals(PendingCollateralMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingCollateralMetric item = PendingCollateralMetrics.newPendingCollateralMetric("code-80", "title-882");
        try {
            item.moveTo(PendingCollateralMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCollateralMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingCollateralMetric item = PendingCollateralMetrics.newPendingCollateralMetric("code-80", "title-882");
        item.setStatus(PendingCollateralMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCollateralMetricStatus.REQUESTED), "move");
    }
}
