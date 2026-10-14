package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyLiquidityThresholdTest {
    @Test
    void startsInOpen() {
        LegacyLiquidityThreshold item = LegacyLiquidityThresholds.newLegacyLiquidityThreshold("code-192", "label-616");
        assertEquals(LegacyLiquidityThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LegacyLiquidityThreshold item = LegacyLiquidityThresholds.newLegacyLiquidityThreshold("code-192", "label-616");
        try {
            item.moveTo(LegacyLiquidityThresholdStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyLiquidityThresholdStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyLiquidityThreshold item = LegacyLiquidityThresholds.newLegacyLiquidityThreshold("code-192", "label-616");
        item.setStatus(LegacyLiquidityThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyLiquidityThresholdStatus.OPEN), "move");
    }
}
