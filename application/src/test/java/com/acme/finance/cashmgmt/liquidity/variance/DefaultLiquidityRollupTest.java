package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultLiquidityRollupTest {
    @Test
    void startsInCreated() {
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("code-971", "title-998");
        assertEquals(DefaultLiquidityRollupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("code-971", "title-998");
        try {
            item.moveTo(DefaultLiquidityRollupStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultLiquidityRollupStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("code-971", "title-998");
        item.setStatus(DefaultLiquidityRollupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultLiquidityRollupStatus.CREATED), "move");
    }
}
