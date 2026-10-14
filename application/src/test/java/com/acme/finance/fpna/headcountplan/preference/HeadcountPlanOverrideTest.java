package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanOverrideTest {
    @Test
    void startsInPlanned() {
        HeadcountPlanOverride item = HeadcountPlanOverrides.newHeadcountPlanOverride("code-852", "name-277");
        assertEquals(HeadcountPlanOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        HeadcountPlanOverride item = HeadcountPlanOverrides.newHeadcountPlanOverride("code-852", "name-277");
        try {
            item.moveTo(HeadcountPlanOverrideStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanOverrideStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        HeadcountPlanOverride item = HeadcountPlanOverrides.newHeadcountPlanOverride("code-852", "name-277");
        item.setStatus(HeadcountPlanOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanOverrideStatus.PLANNED), "move");
    }
}
