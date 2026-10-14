package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSubmissionRequestTest {
    @Test
    void startsInOpen() {
        StrictSubmissionRequest item = StrictSubmissionRequests.newStrictSubmissionRequest("code-219", "name-921");
        assertEquals(StrictSubmissionRequestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StrictSubmissionRequest item = StrictSubmissionRequests.newStrictSubmissionRequest("code-219", "name-921");
        try {
            item.moveTo(StrictSubmissionRequestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictSubmissionRequestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictSubmissionRequest item = StrictSubmissionRequests.newStrictSubmissionRequest("code-219", "name-921");
        item.setStatus(StrictSubmissionRequestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictSubmissionRequestStatus.OPEN), "move");
    }
}
