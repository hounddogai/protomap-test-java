package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquiditySnapshotTest {
    @Test
    void startsInOpen() {
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("code-936", "label-697");
        assertEquals(LiquiditySnapshotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("code-936", "label-697");
        try {
            item.moveTo(LiquiditySnapshotStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquiditySnapshotStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("code-936", "label-697");
        item.setStatus(LiquiditySnapshotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquiditySnapshotStatus.OPEN), "move");
    }
}
