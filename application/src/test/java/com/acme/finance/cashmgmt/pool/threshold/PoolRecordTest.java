package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRecordTest {
    @Test
    void startsInIdle() {
        PoolRecord item = PoolRecords.newPoolRecord("code-812", "name-171");
        assertEquals(PoolRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PoolRecord item = PoolRecords.newPoolRecord("code-812", "name-171");
        try {
            item.moveTo(PoolRecordStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolRecordStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PoolRecord item = PoolRecords.newPoolRecord("code-812", "name-171");
        item.setStatus(PoolRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolRecordStatus.IDLE), "move");
    }
}
