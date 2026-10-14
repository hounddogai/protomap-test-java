package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionWindowTest {
    @Test
    void startsInDraft() {
        AdaptiveSubmissionWindow item = AdaptiveSubmissionWindows.newAdaptiveSubmissionWindow("code-931", "name-177");
        assertEquals(AdaptiveSubmissionWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AdaptiveSubmissionWindow item = AdaptiveSubmissionWindows.newAdaptiveSubmissionWindow("code-931", "name-177");
        try {
            item.moveTo(AdaptiveSubmissionWindowStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveSubmissionWindowStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveSubmissionWindow item = AdaptiveSubmissionWindows.newAdaptiveSubmissionWindow("code-931", "name-177");
        item.setStatus(AdaptiveSubmissionWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveSubmissionWindowStatus.DRAFT), "move");
    }
}
