package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSnapshotTest {
    @Test
    void startsInRequested() {
        PrimaryLimitBreachSnapshot item = PrimaryLimitBreachSnapshots.newPrimaryLimitBreachSnapshot("code-237", "label-996");
        assertEquals(PrimaryLimitBreachSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryLimitBreachSnapshot item = PrimaryLimitBreachSnapshots.newPrimaryLimitBreachSnapshot("code-237", "label-996");
        try {
            item.moveTo(PrimaryLimitBreachSnapshotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryLimitBreachSnapshotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryLimitBreachSnapshot item = PrimaryLimitBreachSnapshots.newPrimaryLimitBreachSnapshot("code-237", "label-996");
        item.setStatus(PrimaryLimitBreachSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryLimitBreachSnapshotStatus.REQUESTED), "move");
    }
}
