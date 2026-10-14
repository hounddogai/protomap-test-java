package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityMappingTest {
    @Test
    void startsInOpen() {
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("code-543", "title-370");
        assertEquals(LiquidityMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("code-543", "title-370");
        try {
            item.moveTo(LiquidityMappingStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityMappingStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("code-543", "title-370");
        item.setStatus(LiquidityMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityMappingStatus.OPEN), "move");
    }
}
