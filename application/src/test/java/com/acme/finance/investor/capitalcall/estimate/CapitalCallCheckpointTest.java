package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallCheckpointTest {
    @Test
    void startsInCreated() {
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("code-437", "label-207");
        assertEquals(CapitalCallCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("code-437", "label-207");
        try {
            item.moveTo(CapitalCallCheckpointStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallCheckpointStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("code-437", "label-207");
        item.setStatus(CapitalCallCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallCheckpointStatus.CREATED), "move");
    }
}
