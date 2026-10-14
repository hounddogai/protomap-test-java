package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledSubmissionProfileTest {
    @Test
    void startsInPlanned() {
        ScheduledSubmissionProfile item = ScheduledSubmissionProfiles.newScheduledSubmissionProfile("code-394", "label-69");
        assertEquals(ScheduledSubmissionProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ScheduledSubmissionProfile item = ScheduledSubmissionProfiles.newScheduledSubmissionProfile("code-394", "label-69");
        try {
            item.moveTo(ScheduledSubmissionProfileStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledSubmissionProfileStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledSubmissionProfile item = ScheduledSubmissionProfiles.newScheduledSubmissionProfile("code-394", "label-69");
        item.setStatus(ScheduledSubmissionProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledSubmissionProfileStatus.PLANNED), "move");
    }
}
