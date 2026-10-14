package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationSnapshotTest {
    @Test
    void startsInRequested() {
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("code-55", "title-438");
        assertEquals(LegacyAllocationSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("code-55", "title-438");
        try {
            item.moveTo(LegacyAllocationSnapshotStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAllocationSnapshotStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("code-55", "title-438");
        item.setStatus(LegacyAllocationSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAllocationSnapshotStatus.REQUESTED), "move");
    }
}
