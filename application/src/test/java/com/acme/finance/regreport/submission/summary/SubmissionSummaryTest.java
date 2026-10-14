package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionSummaryTest {
    @Test
    void startsInIdle() {
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("code-151", "label-558");
        assertEquals(SubmissionSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("code-151", "label-558");
        try {
            item.moveTo(SubmissionSummaryStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionSummaryStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("code-151", "label-558");
        item.setStatus(SubmissionSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionSummaryStatus.IDLE), "move");
    }
}
