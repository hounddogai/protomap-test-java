package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCollateralEstimateTest {
    @Test
    void startsInPlanned() {
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("code-680", "name-631");
        assertEquals(FallbackCollateralEstimateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("code-680", "name-631");
        try {
            item.moveTo(FallbackCollateralEstimateStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackCollateralEstimateStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackCollateralEstimate item = FallbackCollateralEstimates.newFallbackCollateralEstimate("code-680", "name-631");
        item.setStatus(FallbackCollateralEstimateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackCollateralEstimateStatus.PLANNED), "move");
    }
}
