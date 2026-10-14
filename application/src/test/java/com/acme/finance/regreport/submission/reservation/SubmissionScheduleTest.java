package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionScheduleTest {
    @Test
    void startsInPlanned() {
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("code-431", "label-59");
        assertEquals(SubmissionScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("code-431", "label-59");
        try {
            item.moveTo(SubmissionScheduleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionScheduleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("code-431", "label-59");
        item.setStatus(SubmissionScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionScheduleStatus.PLANNED), "move");
    }
}
