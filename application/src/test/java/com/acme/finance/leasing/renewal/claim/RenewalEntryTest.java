package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalEntryTest {
    @Test
    void startsInDraft() {
        RenewalEntry item = RenewalEntries.newRenewalEntry("code-939", "label-633");
        assertEquals(RenewalEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        RenewalEntry item = RenewalEntries.newRenewalEntry("code-939", "label-633");
        try {
            item.moveTo(RenewalEntryStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalEntryStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RenewalEntry item = RenewalEntries.newRenewalEntry("code-939", "label-633");
        item.setStatus(RenewalEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalEntryStatus.DRAFT), "move");
    }
}
