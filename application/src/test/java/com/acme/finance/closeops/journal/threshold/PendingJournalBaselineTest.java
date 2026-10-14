package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingJournalBaselineTest {
    @Test
    void startsInRequested() {
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("code-633", "name-412");
        assertEquals(PendingJournalBaselineStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("code-633", "name-412");
        try {
            item.moveTo(PendingJournalBaselineStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingJournalBaselineStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("code-633", "name-412");
        item.setStatus(PendingJournalBaselineStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingJournalBaselineStatus.REQUESTED), "move");
    }
}
