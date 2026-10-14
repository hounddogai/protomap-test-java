package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnBatchTest {
    @Test
    void startsInPlanned() {
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("code-609", "name-522");
        assertEquals(PrimaryStatutoryReturnBatchStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("code-609", "name-522");
        try {
            item.moveTo(PrimaryStatutoryReturnBatchStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryStatutoryReturnBatchStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("code-609", "name-522");
        item.setStatus(PrimaryStatutoryReturnBatchStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryStatutoryReturnBatchStatus.PLANNED), "move");
    }
}
