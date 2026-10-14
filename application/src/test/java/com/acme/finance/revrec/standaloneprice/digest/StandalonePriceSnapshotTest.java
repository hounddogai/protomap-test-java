package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceSnapshotTest {
    @Test
    void startsInRequested() {
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("code-858", "label-44");
        assertEquals(StandalonePriceSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("code-858", "label-44");
        try {
            item.moveTo(StandalonePriceSnapshotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceSnapshotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("code-858", "label-44");
        item.setStatus(StandalonePriceSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceSnapshotStatus.REQUESTED), "move");
    }
}
