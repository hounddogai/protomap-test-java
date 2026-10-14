package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionCheckpointTest {
    @Test
    void startsInOpen() {
        SubmissionCheckpoint item = SubmissionCheckpoints.newSubmissionCheckpoint("code-249", "title-764");
        assertEquals(SubmissionCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        SubmissionCheckpoint item = SubmissionCheckpoints.newSubmissionCheckpoint("code-249", "title-764");
        try {
            item.moveTo(SubmissionCheckpointStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionCheckpointStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SubmissionCheckpoint item = SubmissionCheckpoints.newSubmissionCheckpoint("code-249", "title-764");
        item.setStatus(SubmissionCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionCheckpointStatus.OPEN), "move");
    }
}
