package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingScenarioMilestoneTest {
    @Test
    void startsInRequested() {
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("code-923", "label-159");
        assertEquals(RollingScenarioMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("code-923", "label-159");
        try {
            item.moveTo(RollingScenarioMilestoneStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingScenarioMilestoneStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("code-923", "label-159");
        item.setStatus(RollingScenarioMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingScenarioMilestoneStatus.REQUESTED), "move");
    }
}
