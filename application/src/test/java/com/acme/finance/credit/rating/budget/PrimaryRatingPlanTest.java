package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingPlanTest {
    @Test
    void startsInIdle() {
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("code-103", "label-477");
        assertEquals(PrimaryRatingPlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("code-103", "label-477");
        try {
            item.moveTo(PrimaryRatingPlanStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryRatingPlanStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("code-103", "label-477");
        item.setStatus(PrimaryRatingPlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryRatingPlanStatus.IDLE), "move");
    }
}
