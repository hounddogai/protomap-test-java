package com.acme.finance.cashmgmt.liquidity.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityOverrideTest {
    @Test
    void startsInRequested() {
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("code-795", "title-979");
        assertEquals(LiquidityOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("code-795", "title-979");
        try {
            item.moveTo(LiquidityOverrideStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityOverrideStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("code-795", "title-979");
        item.setStatus(LiquidityOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityOverrideStatus.REQUESTED), "move");
    }
}
