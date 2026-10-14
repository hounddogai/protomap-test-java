package com.acme.finance.closeops.journal.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalBatchTest {
    @Test
    void startsInIdle() {
        JournalBatch item = JournalBatches.newJournalBatch("code-658", "title-807");
        assertEquals(JournalBatchStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        JournalBatch item = JournalBatches.newJournalBatch("code-658", "title-807");
        try {
            item.moveTo(JournalBatchStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalBatchStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        JournalBatch item = JournalBatches.newJournalBatch("code-658", "title-807");
        item.setStatus(JournalBatchStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalBatchStatus.IDLE), "move");
    }
}
