package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionThresholdTest {
    @Test
    void startsInDraft() {
        AdaptiveSubmissionThreshold item = AdaptiveSubmissionThresholds.newAdaptiveSubmissionThreshold("code-424", "name-123");
        assertEquals(AdaptiveSubmissionThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AdaptiveSubmissionThreshold item = AdaptiveSubmissionThresholds.newAdaptiveSubmissionThreshold("code-424", "name-123");
        try {
            item.moveTo(AdaptiveSubmissionThresholdStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveSubmissionThresholdStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveSubmissionThreshold item = AdaptiveSubmissionThresholds.newAdaptiveSubmissionThreshold("code-424", "name-123");
        item.setStatus(AdaptiveSubmissionThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveSubmissionThresholdStatus.DRAFT), "move");
    }
}
