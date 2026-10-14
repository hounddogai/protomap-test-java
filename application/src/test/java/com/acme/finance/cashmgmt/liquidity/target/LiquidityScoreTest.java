package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityScoreTest {
    @Test
    void startsInRequested() {
        LiquidityScore item = LiquidityScores.newLiquidityScore("code-622", "name-356");
        assertEquals(LiquidityScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        LiquidityScore item = LiquidityScores.newLiquidityScore("code-622", "name-356");
        try {
            item.moveTo(LiquidityScoreStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityScoreStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LiquidityScore item = LiquidityScores.newLiquidityScore("code-622", "name-356");
        item.setStatus(LiquidityScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityScoreStatus.REQUESTED), "move");
    }
}
