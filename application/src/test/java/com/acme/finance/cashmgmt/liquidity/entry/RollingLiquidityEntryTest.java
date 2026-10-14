package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLiquidityEntryTest {
    @Test
    void startsInIdle() {
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("code-344", "title-110");
        assertEquals(RollingLiquidityEntryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("code-344", "title-110");
        try {
            item.moveTo(RollingLiquidityEntryStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingLiquidityEntryStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("code-344", "title-110");
        item.setStatus(RollingLiquidityEntryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingLiquidityEntryStatus.IDLE), "move");
    }
}
