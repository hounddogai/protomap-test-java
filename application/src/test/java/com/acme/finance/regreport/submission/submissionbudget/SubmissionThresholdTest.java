package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionThresholdTest {
    @Test
    void startsInRequested() {
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("code-554", "label-52");
        assertEquals(SubmissionThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("code-554", "label-52");
        try {
            item.moveTo(SubmissionThresholdStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionThresholdStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("code-554", "label-52");
        item.setStatus(SubmissionThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionThresholdStatus.REQUESTED), "move");
    }
}
