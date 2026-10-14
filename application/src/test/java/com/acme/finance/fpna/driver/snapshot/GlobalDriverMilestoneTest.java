package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverMilestoneTest {
    @Test
    void startsInOpen() {
        GlobalDriverMilestone item = GlobalDriverMilestones.newGlobalDriverMilestone("code-58", "label-236");
        assertEquals(GlobalDriverMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        GlobalDriverMilestone item = GlobalDriverMilestones.newGlobalDriverMilestone("code-58", "label-236");
        try {
            item.moveTo(GlobalDriverMilestoneStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalDriverMilestoneStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalDriverMilestone item = GlobalDriverMilestones.newGlobalDriverMilestone("code-58", "label-236");
        item.setStatus(GlobalDriverMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalDriverMilestoneStatus.OPEN), "move");
    }
}
