package com.acme.finance.regreport.submission.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSubmissionCheckpointTest {
    @Test
    void startsInCreated() {
        StrictSubmissionCheckpoint item = StrictSubmissionCheckpoints.newStrictSubmissionCheckpoint("code-166", "title-979");
        assertEquals(StrictSubmissionCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        StrictSubmissionCheckpoint item = StrictSubmissionCheckpoints.newStrictSubmissionCheckpoint("code-166", "title-979");
        try {
            item.moveTo(StrictSubmissionCheckpointStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictSubmissionCheckpointStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictSubmissionCheckpoint item = StrictSubmissionCheckpoints.newStrictSubmissionCheckpoint("code-166", "title-979");
        item.setStatus(StrictSubmissionCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictSubmissionCheckpointStatus.CREATED), "move");
    }
}
