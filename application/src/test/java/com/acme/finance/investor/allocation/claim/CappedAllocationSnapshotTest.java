package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationSnapshotTest {
    @Test
    void startsInRequested() {
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("code-918", "title-880");
        assertEquals(CappedAllocationSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("code-918", "title-880");
        try {
            item.moveTo(CappedAllocationSnapshotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedAllocationSnapshotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("code-918", "title-880");
        item.setStatus(CappedAllocationSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedAllocationSnapshotStatus.REQUESTED), "move");
    }
}
