package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendMilestoneTest {
    @Test
    void startsInProposed() {
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("code-904", "label-507");
        assertEquals(PrimaryVendorSpendMilestoneStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("code-904", "label-507");
        try {
            item.moveTo(PrimaryVendorSpendMilestoneStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryVendorSpendMilestoneStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("code-904", "label-507");
        item.setStatus(PrimaryVendorSpendMilestoneStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryVendorSpendMilestoneStatus.PROPOSED), "move");
    }
}
