package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionProfileTest {
    @Test
    void startsInDraft() {
        PlanVersionProfile item = PlanVersionProfiles.newPlanVersionProfile("code-767", "title-150");
        assertEquals(PlanVersionProfileStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PlanVersionProfile item = PlanVersionProfiles.newPlanVersionProfile("code-767", "title-150");
        try {
            item.moveTo(PlanVersionProfileStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionProfileStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PlanVersionProfile item = PlanVersionProfiles.newPlanVersionProfile("code-767", "title-150");
        item.setStatus(PlanVersionProfileStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionProfileStatus.DRAFT), "move");
    }
}
