package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedJournalDraftTest {
    @Test
    void startsInCreated() {
        BatchedJournalDraft item = BatchedJournalDrafts.newBatchedJournalDraft("code-912", "name-99");
        assertEquals(BatchedJournalDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        BatchedJournalDraft item = BatchedJournalDrafts.newBatchedJournalDraft("code-912", "name-99");
        try {
            item.moveTo(BatchedJournalDraftStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedJournalDraftStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedJournalDraft item = BatchedJournalDrafts.newBatchedJournalDraft("code-912", "name-99");
        item.setStatus(BatchedJournalDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedJournalDraftStatus.CREATED), "move");
    }
}
