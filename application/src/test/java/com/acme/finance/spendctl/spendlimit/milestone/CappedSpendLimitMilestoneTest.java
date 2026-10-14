package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedSpendLimitMilestoneTest {
    @Test
    void startsInOpen() {
        CappedSpendLimitMilestone item = CappedSpendLimitMilestones.newCappedSpendLimitMilestone("code-692", "label-931");
        assertEquals(CappedSpendLimitMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CappedSpendLimitMilestone item = CappedSpendLimitMilestones.newCappedSpendLimitMilestone("code-692", "label-931");
        try {
            item.moveTo(CappedSpendLimitMilestoneStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedSpendLimitMilestoneStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedSpendLimitMilestone item = CappedSpendLimitMilestones.newCappedSpendLimitMilestone("code-692", "label-931");
        item.setStatus(CappedSpendLimitMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedSpendLimitMilestoneStatus.OPEN), "move");
    }
}
