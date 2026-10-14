package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionMilestoneTest {
    @Test
    void startsInPlanned() {
        DistributionMilestone item = DistributionMilestones.newDistributionMilestone("code-553", "name-13");
        assertEquals(DistributionMilestoneStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DistributionMilestone item = DistributionMilestones.newDistributionMilestone("code-553", "name-13");
        try {
            item.moveTo(DistributionMilestoneStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionMilestoneStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DistributionMilestone item = DistributionMilestones.newDistributionMilestone("code-553", "name-13");
        item.setStatus(DistributionMilestoneStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionMilestoneStatus.PLANNED), "move");
    }
}
