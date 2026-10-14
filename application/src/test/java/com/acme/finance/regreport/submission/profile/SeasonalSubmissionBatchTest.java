package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSubmissionBatchTest {
    @Test
    void startsInCreated() {
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("code-563", "title-276");
        assertEquals(SeasonalSubmissionBatchStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("code-563", "title-276");
        try {
            item.moveTo(SeasonalSubmissionBatchStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalSubmissionBatchStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("code-563", "title-276");
        item.setStatus(SeasonalSubmissionBatchStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalSubmissionBatchStatus.CREATED), "move");
    }
}
