package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionDraftTest {
    @Test
    void startsInPlanned() {
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("code-480", "name-184");
        assertEquals(AdaptiveSubmissionDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("code-480", "name-184");
        try {
            item.moveTo(AdaptiveSubmissionDraftStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveSubmissionDraftStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("code-480", "name-184");
        item.setStatus(AdaptiveSubmissionDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveSubmissionDraftStatus.PLANNED), "move");
    }
}
