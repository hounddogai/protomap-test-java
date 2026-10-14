package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionDraftTest {
    @Test
    void startsInCreated() {
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("code-355", "label-850");
        assertEquals(LegacyPlanVersionDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("code-355", "label-850");
        try {
            item.moveTo(LegacyPlanVersionDraftStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPlanVersionDraftStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("code-355", "label-850");
        item.setStatus(LegacyPlanVersionDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPlanVersionDraftStatus.CREATED), "move");
    }
}
