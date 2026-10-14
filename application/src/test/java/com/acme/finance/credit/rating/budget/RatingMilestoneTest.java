package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingMilestoneTest {
    @Test
    void startsInProposed() {
        RatingMilestone item = RatingMilestones.newRatingMilestone("code-713", "title-832");
        assertEquals(RatingMilestoneStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RatingMilestone item = RatingMilestones.newRatingMilestone("code-713", "title-832");
        try {
            item.moveTo(RatingMilestoneStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingMilestoneStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RatingMilestone item = RatingMilestones.newRatingMilestone("code-713", "title-832");
        item.setStatus(RatingMilestoneStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingMilestoneStatus.PROPOSED), "move");
    }
}
