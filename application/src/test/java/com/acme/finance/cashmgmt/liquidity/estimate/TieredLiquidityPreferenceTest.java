package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLiquidityPreferenceTest {
    @Test
    void startsInPlanned() {
        TieredLiquidityPreference item = TieredLiquidityPreferences.newTieredLiquidityPreference("code-685", "label-170");
        assertEquals(TieredLiquidityPreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        TieredLiquidityPreference item = TieredLiquidityPreferences.newTieredLiquidityPreference("code-685", "label-170");
        try {
            item.moveTo(TieredLiquidityPreferenceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredLiquidityPreferenceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredLiquidityPreference item = TieredLiquidityPreferences.newTieredLiquidityPreference("code-685", "label-170");
        item.setStatus(TieredLiquidityPreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredLiquidityPreferenceStatus.PLANNED), "move");
    }
}
