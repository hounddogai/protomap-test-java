package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedLiquidityProfileTest {
    @Test
    void startsInDraft() {
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("code-343", "name-957");
        assertEquals(WeightedLiquidityProfileStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("code-343", "name-957");
        try {
            item.moveTo(WeightedLiquidityProfileStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedLiquidityProfileStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("code-343", "name-957");
        item.setStatus(WeightedLiquidityProfileStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedLiquidityProfileStatus.DRAFT), "move");
    }
}
