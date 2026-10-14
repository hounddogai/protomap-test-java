package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquiditySegmentTest {
    @Test
    void startsInDraft() {
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("code-582", "name-38");
        assertEquals(LiquiditySegmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("code-582", "name-38");
        try {
            item.moveTo(LiquiditySegmentStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquiditySegmentStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("code-582", "name-38");
        item.setStatus(LiquiditySegmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquiditySegmentStatus.DRAFT), "move");
    }
}
