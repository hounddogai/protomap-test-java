package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingSubmissionMetricTest {
    @Test
    void startsInPlanned() {
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("code-988", "label-86");
        assertEquals(PendingSubmissionMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("code-988", "label-86");
        try {
            item.moveTo(PendingSubmissionMetricStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingSubmissionMetricStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("code-988", "label-86");
        item.setStatus(PendingSubmissionMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingSubmissionMetricStatus.PLANNED), "move");
    }
}
