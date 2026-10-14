package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyLiquidityTierTest {
    @Test
    void startsInRequested() {
        LegacyLiquidityTier item = LegacyLiquidityTiers.newLegacyLiquidityTier("code-223", "name-158");
        assertEquals(LegacyLiquidityTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LegacyLiquidityTier item = LegacyLiquidityTiers.newLegacyLiquidityTier("code-223", "name-158");
        try {
            item.moveTo(LegacyLiquidityTierStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyLiquidityTierStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyLiquidityTier item = LegacyLiquidityTiers.newLegacyLiquidityTier("code-223", "name-158");
        item.setStatus(LegacyLiquidityTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyLiquidityTierStatus.REQUESTED), "move");
    }
}
