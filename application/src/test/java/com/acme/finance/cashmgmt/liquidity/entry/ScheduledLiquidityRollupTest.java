package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityRollupTest {
    @Test
    void startsInIdle() {
        ScheduledLiquidityRollup item = ScheduledLiquidityRollups.newScheduledLiquidityRollup("code-870", "label-364");
        assertEquals(ScheduledLiquidityRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScheduledLiquidityRollup item = ScheduledLiquidityRollups.newScheduledLiquidityRollup("code-870", "label-364");
        try {
            item.moveTo(ScheduledLiquidityRollupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledLiquidityRollupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduledLiquidityRollup item = ScheduledLiquidityRollups.newScheduledLiquidityRollup("code-870", "label-364");
        item.setStatus(ScheduledLiquidityRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledLiquidityRollupStatus.IDLE), "move");
    }
}
