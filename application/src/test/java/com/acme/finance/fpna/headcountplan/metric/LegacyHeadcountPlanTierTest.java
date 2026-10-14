package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyHeadcountPlanTierTest {
    @Test
    void startsInProposed() {
        LegacyHeadcountPlanTier item = LegacyHeadcountPlanTiers.newLegacyHeadcountPlanTier("code-225", "name-86");
        assertEquals(LegacyHeadcountPlanTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LegacyHeadcountPlanTier item = LegacyHeadcountPlanTiers.newLegacyHeadcountPlanTier("code-225", "name-86");
        try {
            item.moveTo(LegacyHeadcountPlanTierStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyHeadcountPlanTierStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyHeadcountPlanTier item = LegacyHeadcountPlanTiers.newLegacyHeadcountPlanTier("code-225", "name-86");
        item.setStatus(LegacyHeadcountPlanTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyHeadcountPlanTierStatus.PROPOSED), "move");
    }
}
