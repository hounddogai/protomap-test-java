package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityTemplateTest {
    @Test
    void startsInPlanned() {
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("code-231", "title-879");
        assertEquals(LiquidityTemplateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("code-231", "title-879");
        try {
            item.moveTo(LiquidityTemplateStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityTemplateStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("code-231", "title-879");
        item.setStatus(LiquidityTemplateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityTemplateStatus.PLANNED), "move");
    }
}
