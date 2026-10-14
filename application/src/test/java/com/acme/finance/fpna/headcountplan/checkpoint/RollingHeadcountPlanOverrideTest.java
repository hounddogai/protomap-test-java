package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanOverrideTest {
    @Test
    void startsInOpen() {
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("code-197", "title-69");
        assertEquals(RollingHeadcountPlanOverrideStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("code-197", "title-69");
        try {
            item.moveTo(RollingHeadcountPlanOverrideStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingHeadcountPlanOverrideStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("code-197", "title-69");
        item.setStatus(RollingHeadcountPlanOverrideStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingHeadcountPlanOverrideStatus.OPEN), "move");
    }
}
