package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingPlanTest {
    @Test
    void startsInOpen() {
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("code-927", "title-562");
        assertEquals(AdaptiveRatingPlanStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("code-927", "title-562");
        try {
            item.moveTo(AdaptiveRatingPlanStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveRatingPlanStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("code-927", "title-562");
        item.setStatus(AdaptiveRatingPlanStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveRatingPlanStatus.OPEN), "move");
    }
}
