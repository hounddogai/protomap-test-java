package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleBatchTest {
    @Test
    void startsInRequested() {
        ScheduleBatch item = ScheduleBatches.newScheduleBatch("code-266", "label-1");
        assertEquals(ScheduleBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ScheduleBatch item = ScheduleBatches.newScheduleBatch("code-266", "label-1");
        try {
            item.moveTo(ScheduleBatchStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleBatchStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduleBatch item = ScheduleBatches.newScheduleBatch("code-266", "label-1");
        item.setStatus(ScheduleBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleBatchStatus.REQUESTED), "move");
    }
}
