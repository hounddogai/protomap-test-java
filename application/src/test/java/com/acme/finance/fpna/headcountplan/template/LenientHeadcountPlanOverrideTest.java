package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanOverrideTest {
    @Test
    void startsInProposed() {
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("code-795", "title-639");
        assertEquals(LenientHeadcountPlanOverrideStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("code-795", "title-639");
        try {
            item.moveTo(LenientHeadcountPlanOverrideStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientHeadcountPlanOverrideStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("code-795", "title-639");
        item.setStatus(LenientHeadcountPlanOverrideStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientHeadcountPlanOverrideStatus.PROPOSED), "move");
    }
}
