package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingEntryTest {
    @Test
    void startsInRequested() {
        WithholdingEntry item = WithholdingEntries.newWithholdingEntry("code-752", "label-892");
        assertEquals(WithholdingEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        WithholdingEntry item = WithholdingEntries.newWithholdingEntry("code-752", "label-892");
        try {
            item.moveTo(WithholdingEntryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingEntryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WithholdingEntry item = WithholdingEntries.newWithholdingEntry("code-752", "label-892");
        item.setStatus(WithholdingEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingEntryStatus.REQUESTED), "move");
    }
}
