package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingPlanTest {
    @Test
    void startsInProposed() {
        RatingPlan item = RatingPlans.newRatingPlan("code-674", "label-34");
        assertEquals(RatingPlanStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RatingPlan item = RatingPlans.newRatingPlan("code-674", "label-34");
        try {
            item.moveTo(RatingPlanStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingPlanStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RatingPlan item = RatingPlans.newRatingPlan("code-674", "label-34");
        item.setStatus(RatingPlanStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingPlanStatus.PROPOSED), "move");
    }
}
