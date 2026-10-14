package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualEntryTest {
    @Test
    void startsInRequested() {
        AccrualEntry item = AccrualEntries.newAccrualEntry("code-394", "title-184");
        assertEquals(AccrualEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AccrualEntry item = AccrualEntries.newAccrualEntry("code-394", "title-184");
        try {
            item.moveTo(AccrualEntryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualEntryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AccrualEntry item = AccrualEntries.newAccrualEntry("code-394", "title-184");
        item.setStatus(AccrualEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualEntryStatus.REQUESTED), "move");
    }
}
