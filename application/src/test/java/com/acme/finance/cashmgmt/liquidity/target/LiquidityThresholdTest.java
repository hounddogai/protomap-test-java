package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityThresholdTest {
    @Test
    void startsInDraft() {
        LiquidityThreshold item = LiquidityThresholds.newLiquidityThreshold("code-754", "name-309");
        assertEquals(LiquidityThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LiquidityThreshold item = LiquidityThresholds.newLiquidityThreshold("code-754", "name-309");
        try {
            item.moveTo(LiquidityThresholdStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityThresholdStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LiquidityThreshold item = LiquidityThresholds.newLiquidityThreshold("code-754", "name-309");
        item.setStatus(LiquidityThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityThresholdStatus.DRAFT), "move");
    }
}
