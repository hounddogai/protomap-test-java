package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationSnapshotTest {
    @Test
    void startsInPlanned() {
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-755", "label-315");
        assertEquals(AllocationSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-755", "label-315");
        try {
            item.moveTo(AllocationSnapshotStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationSnapshotStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-755", "label-315");
        item.setStatus(AllocationSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationSnapshotStatus.PLANNED), "move");
    }
}
