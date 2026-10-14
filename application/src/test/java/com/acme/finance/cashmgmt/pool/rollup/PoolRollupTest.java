package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRollupTest {
    @Test
    void startsInNew() {
        PoolRollup item = PoolRollups.newPoolRollup("code-351", "name-751");
        assertEquals(PoolRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PoolRollup item = PoolRollups.newPoolRollup("code-351", "name-751");
        try {
            item.moveTo(PoolRollupStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolRollupStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PoolRollup item = PoolRollups.newPoolRollup("code-351", "name-751");
        item.setStatus(PoolRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolRollupStatus.NEW), "move");
    }
}
