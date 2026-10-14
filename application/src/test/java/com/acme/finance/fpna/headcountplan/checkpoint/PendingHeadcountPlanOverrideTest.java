package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanOverrideTest {
    @Test
    void startsInRequested() {
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("code-373", "label-309");
        assertEquals(PendingHeadcountPlanOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("code-373", "label-309");
        try {
            item.moveTo(PendingHeadcountPlanOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingHeadcountPlanOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("code-373", "label-309");
        item.setStatus(PendingHeadcountPlanOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingHeadcountPlanOverrideStatus.REQUESTED), "move");
    }
}
