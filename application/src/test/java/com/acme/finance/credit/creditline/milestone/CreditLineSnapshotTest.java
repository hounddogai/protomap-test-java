package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineSnapshotTest {
    @Test
    void startsInRequested() {
        CreditLineSnapshot item = CreditLineSnapshots.newCreditLineSnapshot("code-355", "name-960");
        assertEquals(CreditLineSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CreditLineSnapshot item = CreditLineSnapshots.newCreditLineSnapshot("code-355", "name-960");
        try {
            item.moveTo(CreditLineSnapshotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineSnapshotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CreditLineSnapshot item = CreditLineSnapshots.newCreditLineSnapshot("code-355", "name-960");
        item.setStatus(CreditLineSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineSnapshotStatus.REQUESTED), "move");
    }
}
