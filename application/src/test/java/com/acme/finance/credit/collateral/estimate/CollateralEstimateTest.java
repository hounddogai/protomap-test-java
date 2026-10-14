package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralEstimateTest {
    @Test
    void startsInDraft() {
        CollateralEstimate item = CollateralEstimates.newCollateralEstimate("code-543", "name-882");
        assertEquals(CollateralEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CollateralEstimate item = CollateralEstimates.newCollateralEstimate("code-543", "name-882");
        try {
            item.moveTo(CollateralEstimateStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralEstimateStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CollateralEstimate item = CollateralEstimates.newCollateralEstimate("code-543", "name-882");
        item.setStatus(CollateralEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralEstimateStatus.DRAFT), "move");
    }
}
