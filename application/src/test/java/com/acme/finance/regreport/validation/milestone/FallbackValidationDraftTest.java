package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackValidationDraftTest {
    @Test
    void startsInNew() {
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("code-913", "label-78");
        assertEquals(FallbackValidationDraftStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("code-913", "label-78");
        try {
            item.moveTo(FallbackValidationDraftStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackValidationDraftStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("code-913", "label-78");
        item.setStatus(FallbackValidationDraftStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackValidationDraftStatus.NEW), "move");
    }
}
