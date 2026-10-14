package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionExceptionTest {
    @Test
    void startsInRequested() {
        SubmissionException item = SubmissionExceptions.newSubmissionException("code-577", "title-6");
        assertEquals(SubmissionExceptionStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SubmissionException item = SubmissionExceptions.newSubmissionException("code-577", "title-6");
        try {
            item.moveTo(SubmissionExceptionStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionExceptionStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SubmissionException item = SubmissionExceptions.newSubmissionException("code-577", "title-6");
        item.setStatus(SubmissionExceptionStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionExceptionStatus.REQUESTED), "move");
    }
}
