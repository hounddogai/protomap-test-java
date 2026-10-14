package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolGroupTest {
    @Test
    void startsInNew() {
        PoolGroup item = PoolGroups.newPoolGroup("code-176", "title-67");
        assertEquals(PoolGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PoolGroup item = PoolGroups.newPoolGroup("code-176", "title-67");
        try {
            item.moveTo(PoolGroupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolGroupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PoolGroup item = PoolGroups.newPoolGroup("code-176", "title-67");
        item.setStatus(PoolGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolGroupStatus.NEW), "move");
    }
}
