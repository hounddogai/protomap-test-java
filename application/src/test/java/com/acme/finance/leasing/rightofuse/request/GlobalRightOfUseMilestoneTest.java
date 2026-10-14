package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseMilestoneTest {
    @Test
    void startsInPlanned() {
        GlobalRightOfUseMilestone item = GlobalRightOfUseMilestones.newGlobalRightOfUseMilestone("code-980", "label-833");
        assertEquals(GlobalRightOfUseMilestoneStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        GlobalRightOfUseMilestone item = GlobalRightOfUseMilestones.newGlobalRightOfUseMilestone("code-980", "label-833");
        try {
            item.moveTo(GlobalRightOfUseMilestoneStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalRightOfUseMilestoneStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalRightOfUseMilestone item = GlobalRightOfUseMilestones.newGlobalRightOfUseMilestone("code-980", "label-833");
        item.setStatus(GlobalRightOfUseMilestoneStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalRightOfUseMilestoneStatus.PLANNED), "move");
    }
}
