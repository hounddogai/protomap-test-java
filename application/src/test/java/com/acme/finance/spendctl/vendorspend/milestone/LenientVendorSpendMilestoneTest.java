package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVendorSpendMilestoneTest {
    @Test
    void startsInCreated() {
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("code-525", "name-609");
        assertEquals(LenientVendorSpendMilestoneStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("code-525", "name-609");
        try {
            item.moveTo(LenientVendorSpendMilestoneStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientVendorSpendMilestoneStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("code-525", "name-609");
        item.setStatus(LenientVendorSpendMilestoneStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientVendorSpendMilestoneStatus.CREATED), "move");
    }
}
