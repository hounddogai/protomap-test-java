package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityCheckpointTest {
    @Test
    void startsInCreated() {
        LiquidityCheckpoint item = LiquidityCheckpoints.newLiquidityCheckpoint("code-757", "label-96");
        assertEquals(LiquidityCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        LiquidityCheckpoint item = LiquidityCheckpoints.newLiquidityCheckpoint("code-757", "label-96");
        try {
            item.moveTo(LiquidityCheckpointStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityCheckpointStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LiquidityCheckpoint item = LiquidityCheckpoints.newLiquidityCheckpoint("code-757", "label-96");
        item.setStatus(LiquidityCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityCheckpointStatus.CREATED), "move");
    }
}
