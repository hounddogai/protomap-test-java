package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryScheduleBatchTest {
    @Test
    void startsInDraft() {
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("code-936", "title-282");
        assertEquals(PrimaryScheduleBatchStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("code-936", "title-282");
        try {
            item.moveTo(PrimaryScheduleBatchStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryScheduleBatchStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("code-936", "title-282");
        item.setStatus(PrimaryScheduleBatchStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryScheduleBatchStatus.DRAFT), "move");
    }
}
