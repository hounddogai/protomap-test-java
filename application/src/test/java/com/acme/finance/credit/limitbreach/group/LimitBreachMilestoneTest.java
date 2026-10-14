package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachMilestoneTest {
    @Test
    void startsInRequested() {
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("code-394", "label-87");
        assertEquals(LimitBreachMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("code-394", "label-87");
        try {
            item.moveTo(LimitBreachMilestoneStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachMilestoneStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("code-394", "label-87");
        item.setStatus(LimitBreachMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachMilestoneStatus.REQUESTED), "move");
    }
}
