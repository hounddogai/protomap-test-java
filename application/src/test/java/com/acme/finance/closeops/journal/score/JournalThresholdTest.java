package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalThresholdTest {
    @Test
    void startsInIdle() {
        JournalThreshold item = JournalThresholds.newJournalThreshold("code-706", "title-146");
        assertEquals(JournalThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        JournalThreshold item = JournalThresholds.newJournalThreshold("code-706", "title-146");
        try {
            item.moveTo(JournalThresholdStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalThresholdStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        JournalThreshold item = JournalThresholds.newJournalThreshold("code-706", "title-146");
        item.setStatus(JournalThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalThresholdStatus.IDLE), "move");
    }
}
