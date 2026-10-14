package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolSnapshotTest {
    @Test
    void startsInProposed() {
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("code-401", "name-701");
        assertEquals(PoolSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("code-401", "name-701");
        try {
            item.moveTo(PoolSnapshotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolSnapshotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("code-401", "name-701");
        item.setStatus(PoolSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolSnapshotStatus.PROPOSED), "move");
    }
}
