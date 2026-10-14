package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLiquidityMappingTest {
    @Test
    void startsInOpen() {
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("code-104", "label-250");
        assertEquals(GlobalLiquidityMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("code-104", "label-250");
        try {
            item.moveTo(GlobalLiquidityMappingStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalLiquidityMappingStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("code-104", "label-250");
        item.setStatus(GlobalLiquidityMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalLiquidityMappingStatus.OPEN), "move");
    }
}
