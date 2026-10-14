package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityPreferenceTest {
    @Test
    void startsInNew() {
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("code-499", "name-23");
        assertEquals(LiquidityPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("code-499", "name-23");
        try {
            item.moveTo(LiquidityPreferenceStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityPreferenceStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("code-499", "name-23");
        item.setStatus(LiquidityPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityPreferenceStatus.NEW), "move");
    }
}
