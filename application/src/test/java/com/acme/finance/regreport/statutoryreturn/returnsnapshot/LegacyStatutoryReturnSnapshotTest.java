package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnSnapshotTest {
    @Test
    void startsInPlanned() {
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("code-449", "label-970");
        assertEquals(LegacyStatutoryReturnSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("code-449", "label-970");
        try {
            item.moveTo(LegacyStatutoryReturnSnapshotStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyStatutoryReturnSnapshotStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("code-449", "label-970");
        item.setStatus(LegacyStatutoryReturnSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyStatutoryReturnSnapshotStatus.PLANNED), "move");
    }
}
