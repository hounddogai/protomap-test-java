package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityTierTest {
    @Test
    void startsInNew() {
        LiquidityTier item = LiquidityTiers.newLiquidityTier("code-661", "label-717");
        assertEquals(LiquidityTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LiquidityTier item = LiquidityTiers.newLiquidityTier("code-661", "label-717");
        try {
            item.moveTo(LiquidityTierStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityTierStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LiquidityTier item = LiquidityTiers.newLiquidityTier("code-661", "label-717");
        item.setStatus(LiquidityTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityTierStatus.NEW), "move");
    }
}
