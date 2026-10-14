package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedTaxReturnCheckpointTest {
    @Test
    void startsInPlanned() {
        CappedTaxReturnCheckpoint item = CappedTaxReturnCheckpoints.newCappedTaxReturnCheckpoint("code-600", "name-664");
        assertEquals(CappedTaxReturnCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        CappedTaxReturnCheckpoint item = CappedTaxReturnCheckpoints.newCappedTaxReturnCheckpoint("code-600", "name-664");
        try {
            item.moveTo(CappedTaxReturnCheckpointStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedTaxReturnCheckpointStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CappedTaxReturnCheckpoint item = CappedTaxReturnCheckpoints.newCappedTaxReturnCheckpoint("code-600", "name-664");
        item.setStatus(CappedTaxReturnCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedTaxReturnCheckpointStatus.PLANNED), "move");
    }
}
