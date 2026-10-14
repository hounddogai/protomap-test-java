package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanAdjustmentTest {
    @Test
    void startsInOpen() {
        AdaptiveHeadcountPlanAdjustment item = AdaptiveHeadcountPlanAdjustments.newAdaptiveHeadcountPlanAdjustment("code-97", "name-887");
        assertEquals(AdaptiveHeadcountPlanAdjustmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AdaptiveHeadcountPlanAdjustment item = AdaptiveHeadcountPlanAdjustments.newAdaptiveHeadcountPlanAdjustment("code-97", "name-887");
        try {
            item.moveTo(AdaptiveHeadcountPlanAdjustmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveHeadcountPlanAdjustmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveHeadcountPlanAdjustment item = AdaptiveHeadcountPlanAdjustments.newAdaptiveHeadcountPlanAdjustment("code-97", "name-887");
        item.setStatus(AdaptiveHeadcountPlanAdjustmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveHeadcountPlanAdjustmentStatus.OPEN), "move");
    }
}
