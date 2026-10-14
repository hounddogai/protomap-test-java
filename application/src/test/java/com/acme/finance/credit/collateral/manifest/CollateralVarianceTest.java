package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralVarianceTest {
    @Test
    void startsInNew() {
        CollateralVariance item = CollateralVariances.newCollateralVariance("code-991", "label-14");
        assertEquals(CollateralVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        CollateralVariance item = CollateralVariances.newCollateralVariance("code-991", "label-14");
        try {
            item.moveTo(CollateralVarianceStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralVarianceStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CollateralVariance item = CollateralVariances.newCollateralVariance("code-991", "label-14");
        item.setStatus(CollateralVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralVarianceStatus.NEW), "move");
    }
}
