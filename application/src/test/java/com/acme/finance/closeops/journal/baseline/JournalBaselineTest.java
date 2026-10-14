package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalBaselineTest {
    @Test
    void startsInNew() {
        JournalBaseline item = JournalBaselines.newJournalBaseline("code-384", "name-21");
        assertEquals(JournalBaselineStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        JournalBaseline item = JournalBaselines.newJournalBaseline("code-384", "name-21");
        try {
            item.moveTo(JournalBaselineStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalBaselineStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        JournalBaseline item = JournalBaselines.newJournalBaseline("code-384", "name-21");
        item.setStatus(JournalBaselineStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalBaselineStatus.NEW), "move");
    }
}
