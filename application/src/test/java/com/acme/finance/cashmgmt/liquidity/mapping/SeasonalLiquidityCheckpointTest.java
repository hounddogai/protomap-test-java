package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityCheckpointTest {
    @Test
    void startsInPlanned() {
        SeasonalLiquidityCheckpoint item = SeasonalLiquidityCheckpoints.newSeasonalLiquidityCheckpoint("code-629", "label-478");
        assertEquals(SeasonalLiquidityCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        SeasonalLiquidityCheckpoint item = SeasonalLiquidityCheckpoints.newSeasonalLiquidityCheckpoint("code-629", "label-478");
        try {
            item.moveTo(SeasonalLiquidityCheckpointStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalLiquidityCheckpointStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalLiquidityCheckpoint item = SeasonalLiquidityCheckpoints.newSeasonalLiquidityCheckpoint("code-629", "label-478");
        item.setStatus(SeasonalLiquidityCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalLiquidityCheckpointStatus.PLANNED), "move");
    }
}
