package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationSnapshotTest {
    @Test
    void startsInPlanned() {
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-69", "title-978");
        assertEquals(AllocationSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-69", "title-978");
        try {
            item.moveTo(AllocationSnapshotStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationSnapshotStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-69", "title-978");
        item.setStatus(AllocationSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationSnapshotStatus.PLANNED), "move");
    }
}
