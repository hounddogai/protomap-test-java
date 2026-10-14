package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionTest {
    @Test
    void startsInCreated() {
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("code-544", "label-44");
        assertEquals(StrictSubmissionExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("code-544", "label-44");
        try {
            item.moveTo(StrictSubmissionExceptionStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictSubmissionExceptionStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("code-544", "label-44");
        item.setStatus(StrictSubmissionExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictSubmissionExceptionStatus.CREATED), "move");
    }
}
