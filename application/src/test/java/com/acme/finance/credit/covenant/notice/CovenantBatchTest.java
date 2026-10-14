package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantBatchTest {
    @Test
    void startsInOpen() {
        CovenantBatch item = CovenantBatches.newCovenantBatch("code-483", "label-983");
        assertEquals(CovenantBatchStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CovenantBatch item = CovenantBatches.newCovenantBatch("code-483", "label-983");
        try {
            item.moveTo(CovenantBatchStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantBatchStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CovenantBatch item = CovenantBatches.newCovenantBatch("code-483", "label-983");
        item.setStatus(CovenantBatchStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantBatchStatus.OPEN), "move");
    }
}
