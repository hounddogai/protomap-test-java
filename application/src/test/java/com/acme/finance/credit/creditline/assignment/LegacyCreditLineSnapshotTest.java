package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCreditLineSnapshotTest {
    @Test
    void startsInRequested() {
        LegacyCreditLineSnapshot item = LegacyCreditLineSnapshots.newLegacyCreditLineSnapshot("code-838", "label-138");
        assertEquals(LegacyCreditLineSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LegacyCreditLineSnapshot item = LegacyCreditLineSnapshots.newLegacyCreditLineSnapshot("code-838", "label-138");
        try {
            item.moveTo(LegacyCreditLineSnapshotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCreditLineSnapshotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyCreditLineSnapshot item = LegacyCreditLineSnapshots.newLegacyCreditLineSnapshot("code-838", "label-138");
        item.setStatus(LegacyCreditLineSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCreditLineSnapshotStatus.REQUESTED), "move");
    }
}
