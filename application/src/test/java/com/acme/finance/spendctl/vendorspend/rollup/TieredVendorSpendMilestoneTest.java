package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredVendorSpendMilestoneTest {
    @Test
    void startsInProposed() {
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("code-95", "label-468");
        assertEquals(TieredVendorSpendMilestoneStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("code-95", "label-468");
        try {
            item.moveTo(TieredVendorSpendMilestoneStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredVendorSpendMilestoneStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("code-95", "label-468");
        item.setStatus(TieredVendorSpendMilestoneStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredVendorSpendMilestoneStatus.PROPOSED), "move");
    }
}
