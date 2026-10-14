package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingMilestoneTest {
    @Test
    void startsInProposed() {
        WithholdingMilestone item = WithholdingMilestones.newWithholdingMilestone("code-770", "title-449");
        assertEquals(WithholdingMilestoneStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        WithholdingMilestone item = WithholdingMilestones.newWithholdingMilestone("code-770", "title-449");
        try {
            item.moveTo(WithholdingMilestoneStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingMilestoneStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WithholdingMilestone item = WithholdingMilestones.newWithholdingMilestone("code-770", "title-449");
        item.setStatus(WithholdingMilestoneStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingMilestoneStatus.PROPOSED), "move");
    }
}
