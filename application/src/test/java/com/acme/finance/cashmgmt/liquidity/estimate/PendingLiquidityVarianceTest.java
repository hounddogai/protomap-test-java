package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLiquidityVarianceTest {
    @Test
    void startsInNew() {
        PendingLiquidityVariance item = PendingLiquidityVariances.newPendingLiquidityVariance("code-817", "label-198");
        assertEquals(PendingLiquidityVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        PendingLiquidityVariance item = PendingLiquidityVariances.newPendingLiquidityVariance("code-817", "label-198");
        try {
            item.moveTo(PendingLiquidityVarianceStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingLiquidityVarianceStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingLiquidityVariance item = PendingLiquidityVariances.newPendingLiquidityVariance("code-817", "label-198");
        item.setStatus(PendingLiquidityVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingLiquidityVarianceStatus.NEW), "move");
    }
}
