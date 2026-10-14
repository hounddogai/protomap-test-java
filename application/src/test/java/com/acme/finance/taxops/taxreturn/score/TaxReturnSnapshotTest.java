package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnSnapshotTest {
    @Test
    void startsInRequested() {
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("code-318", "name-900");
        assertEquals(TaxReturnSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("code-318", "name-900");
        try {
            item.moveTo(TaxReturnSnapshotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnSnapshotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("code-318", "name-900");
        item.setStatus(TaxReturnSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnSnapshotStatus.REQUESTED), "move");
    }
}
