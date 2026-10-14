package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionBatchTest {
    @Test
    void startsInCreated() {
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("code-188", "title-952");
        assertEquals(SubmissionBatchStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("code-188", "title-952");
        try {
            item.moveTo(SubmissionBatchStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionBatchStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("code-188", "title-952");
        item.setStatus(SubmissionBatchStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionBatchStatus.CREATED), "move");
    }
}
