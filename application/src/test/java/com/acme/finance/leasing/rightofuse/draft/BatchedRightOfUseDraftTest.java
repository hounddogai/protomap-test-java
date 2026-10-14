package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRightOfUseDraftTest {
    @Test
    void startsInPlanned() {
        BatchedRightOfUseDraft item = BatchedRightOfUseDrafts.newBatchedRightOfUseDraft("code-335", "title-913");
        assertEquals(BatchedRightOfUseDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        BatchedRightOfUseDraft item = BatchedRightOfUseDrafts.newBatchedRightOfUseDraft("code-335", "title-913");
        try {
            item.moveTo(BatchedRightOfUseDraftStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedRightOfUseDraftStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedRightOfUseDraft item = BatchedRightOfUseDrafts.newBatchedRightOfUseDraft("code-335", "title-913");
        item.setStatus(BatchedRightOfUseDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedRightOfUseDraftStatus.PLANNED), "move");
    }
}
