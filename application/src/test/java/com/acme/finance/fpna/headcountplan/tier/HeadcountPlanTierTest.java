package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanTierTest {
    @Test
    void startsInNew() {
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("code-569", "title-339");
        assertEquals(HeadcountPlanTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("code-569", "title-339");
        try {
            item.moveTo(HeadcountPlanTierStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanTierStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("code-569", "title-339");
        item.setStatus(HeadcountPlanTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanTierStatus.NEW), "move");
    }
}
