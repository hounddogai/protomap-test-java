package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineCheckpointTest {
    @Test
    void startsInPlanned() {
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("code-233", "title-753");
        assertEquals(CreditLineCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("code-233", "title-753");
        try {
            item.moveTo(CreditLineCheckpointStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineCheckpointStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("code-233", "title-753");
        item.setStatus(CreditLineCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineCheckpointStatus.PLANNED), "move");
    }
}
