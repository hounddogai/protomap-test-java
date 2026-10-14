package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseMilestoneTest {
    @Test
    void startsInCreated() {
        StrictPeriodCloseMilestone item = StrictPeriodCloseMilestones.newStrictPeriodCloseMilestone("code-966", "label-334");
        assertEquals(StrictPeriodCloseMilestoneStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictPeriodCloseMilestone item = StrictPeriodCloseMilestones.newStrictPeriodCloseMilestone("code-966", "label-334");
        try {
            item.moveTo(StrictPeriodCloseMilestoneStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPeriodCloseMilestoneStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictPeriodCloseMilestone item = StrictPeriodCloseMilestones.newStrictPeriodCloseMilestone("code-966", "label-334");
        item.setStatus(StrictPeriodCloseMilestoneStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPeriodCloseMilestoneStatus.CREATED), "move");
    }
}
