package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionMetricTest {
    @Test
    void startsInNew() {
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("code-616", "label-330");
        assertEquals(SubmissionMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("code-616", "label-330");
        try {
            item.moveTo(SubmissionMetricStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionMetricStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("code-616", "label-330");
        item.setStatus(SubmissionMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionMetricStatus.NEW), "move");
    }
}
