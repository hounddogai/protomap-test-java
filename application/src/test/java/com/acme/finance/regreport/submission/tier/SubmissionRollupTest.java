package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionRollupTest {
    @Test
    void startsInCreated() {
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("code-384", "title-569");
        assertEquals(SubmissionRollupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("code-384", "title-569");
        try {
            item.moveTo(SubmissionRollupStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionRollupStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("code-384", "title-569");
        item.setStatus(SubmissionRollupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionRollupStatus.CREATED), "move");
    }
}
