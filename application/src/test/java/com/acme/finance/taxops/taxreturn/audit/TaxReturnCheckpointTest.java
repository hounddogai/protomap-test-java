package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnCheckpointTest {
    @Test
    void startsInNew() {
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("code-225", "name-398");
        assertEquals(TaxReturnCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("code-225", "name-398");
        try {
            item.moveTo(TaxReturnCheckpointStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnCheckpointStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("code-225", "name-398");
        item.setStatus(TaxReturnCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnCheckpointStatus.NEW), "move");
    }
}
