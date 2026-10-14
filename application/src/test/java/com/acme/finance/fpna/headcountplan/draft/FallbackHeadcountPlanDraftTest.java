package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanDraftTest {
    @Test
    void startsInNew() {
        FallbackHeadcountPlanDraft item = FallbackHeadcountPlanDrafts.newFallbackHeadcountPlanDraft("code-756", "title-954");
        assertEquals(FallbackHeadcountPlanDraftStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FallbackHeadcountPlanDraft item = FallbackHeadcountPlanDrafts.newFallbackHeadcountPlanDraft("code-756", "title-954");
        try {
            item.moveTo(FallbackHeadcountPlanDraftStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackHeadcountPlanDraftStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackHeadcountPlanDraft item = FallbackHeadcountPlanDrafts.newFallbackHeadcountPlanDraft("code-756", "title-954");
        item.setStatus(FallbackHeadcountPlanDraftStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackHeadcountPlanDraftStatus.NEW), "move");
    }
}
