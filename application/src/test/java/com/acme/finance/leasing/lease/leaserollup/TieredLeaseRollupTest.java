package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLeaseRollupTest {
    @Test
    void startsInNew() {
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("code-854", "name-200");
        assertEquals(TieredLeaseRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("code-854", "name-200");
        try {
            item.moveTo(TieredLeaseRollupStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredLeaseRollupStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("code-854", "name-200");
        item.setStatus(TieredLeaseRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredLeaseRollupStatus.NEW), "move");
    }
}
