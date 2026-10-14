package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseSnapshotTest {
    @Test
    void startsInPlanned() {
        LeaseSnapshot item = LeaseSnapshots.newLeaseSnapshot("code-6", "name-215");
        assertEquals(LeaseSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        LeaseSnapshot item = LeaseSnapshots.newLeaseSnapshot("code-6", "name-215");
        try {
            item.moveTo(LeaseSnapshotStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseSnapshotStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LeaseSnapshot item = LeaseSnapshots.newLeaseSnapshot("code-6", "name-215");
        item.setStatus(LeaseSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseSnapshotStatus.PLANNED), "move");
    }
}
