package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCommitmentThresholdTest {
    @Test
    void startsInNew() {
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("code-955", "title-695");
        assertEquals(DefaultCommitmentThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("code-955", "title-695");
        try {
            item.moveTo(DefaultCommitmentThresholdStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultCommitmentThresholdStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("code-955", "title-695");
        item.setStatus(DefaultCommitmentThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultCommitmentThresholdStatus.NEW), "move");
    }
}
