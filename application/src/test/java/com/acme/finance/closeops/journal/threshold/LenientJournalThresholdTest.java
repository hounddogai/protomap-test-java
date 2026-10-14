package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientJournalThresholdTest {
    @Test
    void startsInNew() {
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("code-513", "title-348");
        assertEquals(LenientJournalThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("code-513", "title-348");
        try {
            item.moveTo(LenientJournalThresholdStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientJournalThresholdStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("code-513", "title-348");
        item.setStatus(LenientJournalThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientJournalThresholdStatus.NEW), "move");
    }
}
