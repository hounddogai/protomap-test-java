package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseRollupTest {
    @Test
    void startsInNew() {
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("code-141", "name-801");
        assertEquals(ManualLeaseRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("code-141", "name-801");
        try {
            item.moveTo(ManualLeaseRollupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualLeaseRollupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("code-141", "name-801");
        item.setStatus(ManualLeaseRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualLeaseRollupStatus.NEW), "move");
    }
}
