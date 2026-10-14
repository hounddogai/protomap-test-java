package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralMilestoneTest {
    @Test
    void startsInCreated() {
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("code-943", "label-707");
        assertEquals(CappedDeferralMilestoneStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("code-943", "label-707");
        try {
            item.moveTo(CappedDeferralMilestoneStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedDeferralMilestoneStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("code-943", "label-707");
        item.setStatus(CappedDeferralMilestoneStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedDeferralMilestoneStatus.CREATED), "move");
    }
}
