package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCollateralMetricTest {
    @Test
    void startsInRequested() {
        PrimaryCollateralMetric item = PrimaryCollateralMetrics.newPrimaryCollateralMetric("code-937", "label-737");
        assertEquals(PrimaryCollateralMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryCollateralMetric item = PrimaryCollateralMetrics.newPrimaryCollateralMetric("code-937", "label-737");
        try {
            item.moveTo(PrimaryCollateralMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryCollateralMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryCollateralMetric item = PrimaryCollateralMetrics.newPrimaryCollateralMetric("code-937", "label-737");
        item.setStatus(PrimaryCollateralMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryCollateralMetricStatus.REQUESTED), "move");
    }
}
