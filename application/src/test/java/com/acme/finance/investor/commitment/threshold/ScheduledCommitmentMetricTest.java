package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCommitmentMetricTest {
    @Test
    void startsInProposed() {
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("code-136", "title-253");
        assertEquals(ScheduledCommitmentMetricStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("code-136", "title-253");
        try {
            item.moveTo(ScheduledCommitmentMetricStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledCommitmentMetricStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("code-136", "title-253");
        item.setStatus(ScheduledCommitmentMetricStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledCommitmentMetricStatus.PROPOSED), "move");
    }
}
