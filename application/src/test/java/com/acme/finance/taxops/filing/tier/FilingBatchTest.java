package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBatchTest {
    @Test
    void startsInOpen() {
        FilingBatch item = FilingBatches.newFilingBatch("code-745", "name-150");
        assertEquals(FilingBatchStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        FilingBatch item = FilingBatches.newFilingBatch("code-745", "name-150");
        try {
            item.moveTo(FilingBatchStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingBatchStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FilingBatch item = FilingBatches.newFilingBatch("code-745", "name-150");
        item.setStatus(FilingBatchStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingBatchStatus.OPEN), "move");
    }
}
