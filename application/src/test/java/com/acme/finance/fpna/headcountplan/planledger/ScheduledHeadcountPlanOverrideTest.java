package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanOverrideTest {
    @Test
    void startsInNew() {
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("code-585", "label-641");
        assertEquals(ScheduledHeadcountPlanOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("code-585", "label-641");
        try {
            item.moveTo(ScheduledHeadcountPlanOverrideStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledHeadcountPlanOverrideStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("code-585", "label-641");
        item.setStatus(ScheduledHeadcountPlanOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledHeadcountPlanOverrideStatus.NEW), "move");
    }
}
