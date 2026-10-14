package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquiditySummaryTest {
    @Test
    void startsInDraft() {
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("code-721", "title-370");
        assertEquals(LiquiditySummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("code-721", "title-370");
        try {
            item.moveTo(LiquiditySummaryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquiditySummaryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("code-721", "title-370");
        item.setStatus(LiquiditySummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquiditySummaryStatus.DRAFT), "move");
    }
}
