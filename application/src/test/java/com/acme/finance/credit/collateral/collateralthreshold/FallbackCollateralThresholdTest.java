package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCollateralThresholdTest {
    @Test
    void startsInIdle() {
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("code-355", "label-936");
        assertEquals(FallbackCollateralThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("code-355", "label-936");
        try {
            item.moveTo(FallbackCollateralThresholdStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackCollateralThresholdStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("code-355", "label-936");
        item.setStatus(FallbackCollateralThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackCollateralThresholdStatus.IDLE), "move");
    }
}
