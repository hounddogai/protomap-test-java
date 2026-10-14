package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLiquidityVarianceTest {
    @Test
    void startsInDraft() {
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("code-595", "label-207");
        assertEquals(CappedLiquidityVarianceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("code-595", "label-207");
        try {
            item.moveTo(CappedLiquidityVarianceStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedLiquidityVarianceStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("code-595", "label-207");
        item.setStatus(CappedLiquidityVarianceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedLiquidityVarianceStatus.DRAFT), "move");
    }
}
