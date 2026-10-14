package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionRequestTest {
    @Test
    void startsInOpen() {
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("code-578", "title-633");
        assertEquals(SubmissionRequestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("code-578", "title-633");
        try {
            item.moveTo(SubmissionRequestStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionRequestStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("code-578", "title-633");
        item.setStatus(SubmissionRequestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionRequestStatus.OPEN), "move");
    }
}
