package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPlanVersionProfileTest {
    @Test
    void startsInProposed() {
        CappedPlanVersionProfile item = CappedPlanVersionProfiles.newCappedPlanVersionProfile("code-418", "label-724");
        assertEquals(CappedPlanVersionProfileStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedPlanVersionProfile item = CappedPlanVersionProfiles.newCappedPlanVersionProfile("code-418", "label-724");
        try {
            item.moveTo(CappedPlanVersionProfileStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPlanVersionProfileStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedPlanVersionProfile item = CappedPlanVersionProfiles.newCappedPlanVersionProfile("code-418", "label-724");
        item.setStatus(CappedPlanVersionProfileStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPlanVersionProfileStatus.PROPOSED), "move");
    }
}
