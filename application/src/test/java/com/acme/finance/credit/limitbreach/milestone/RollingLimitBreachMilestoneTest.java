package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLimitBreachMilestoneTest {
    @Test
    void startsInNew() {
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("code-682", "title-558");
        assertEquals(RollingLimitBreachMilestoneStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("code-682", "title-558");
        try {
            item.moveTo(RollingLimitBreachMilestoneStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingLimitBreachMilestoneStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("code-682", "title-558");
        item.setStatus(RollingLimitBreachMilestoneStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingLimitBreachMilestoneStatus.NEW), "move");
    }
}
