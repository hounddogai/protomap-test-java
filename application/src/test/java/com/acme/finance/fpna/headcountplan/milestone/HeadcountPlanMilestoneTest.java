package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMilestoneTest {
    @Test
    void startsInOpen() {
        HeadcountPlanMilestone item = HeadcountPlanMilestones.newHeadcountPlanMilestone("code-572", "title-275");
        assertEquals(HeadcountPlanMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        HeadcountPlanMilestone item = HeadcountPlanMilestones.newHeadcountPlanMilestone("code-572", "title-275");
        try {
            item.moveTo(HeadcountPlanMilestoneStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanMilestoneStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        HeadcountPlanMilestone item = HeadcountPlanMilestones.newHeadcountPlanMilestone("code-572", "title-275");
        item.setStatus(HeadcountPlanMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanMilestoneStatus.OPEN), "move");
    }
}
