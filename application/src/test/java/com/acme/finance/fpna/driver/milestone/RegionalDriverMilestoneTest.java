package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalDriverMilestoneTest {
    @Test
    void startsInIdle() {
        RegionalDriverMilestone item = RegionalDriverMilestones.newRegionalDriverMilestone("code-552", "name-709");
        assertEquals(RegionalDriverMilestoneStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RegionalDriverMilestone item = RegionalDriverMilestones.newRegionalDriverMilestone("code-552", "name-709");
        try {
            item.moveTo(RegionalDriverMilestoneStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalDriverMilestoneStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalDriverMilestone item = RegionalDriverMilestones.newRegionalDriverMilestone("code-552", "name-709");
        item.setStatus(RegionalDriverMilestoneStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalDriverMilestoneStatus.IDLE), "move");
    }
}
