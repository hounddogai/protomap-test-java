package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseMilestoneTest {
    @Test
    void startsInDraft() {
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("code-706", "title-480");
        assertEquals(RightOfUseMilestoneStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("code-706", "title-480");
        try {
            item.moveTo(RightOfUseMilestoneStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseMilestoneStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("code-706", "title-480");
        item.setStatus(RightOfUseMilestoneStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseMilestoneStatus.DRAFT), "move");
    }
}
