package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralMilestoneTest {
    @Test
    void startsInNew() {
        DeferralMilestone item = DeferralMilestones.newDeferralMilestone("code-20", "title-245");
        assertEquals(DeferralMilestoneStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        DeferralMilestone item = DeferralMilestones.newDeferralMilestone("code-20", "title-245");
        try {
            item.moveTo(DeferralMilestoneStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralMilestoneStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DeferralMilestone item = DeferralMilestones.newDeferralMilestone("code-20", "title-245");
        item.setStatus(DeferralMilestoneStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralMilestoneStatus.NEW), "move");
    }
}
