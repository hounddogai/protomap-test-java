package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendMilestoneTest {
    @Test
    void startsInRequested() {
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("code-478", "name-414");
        assertEquals(RegionalVendorSpendMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("code-478", "name-414");
        try {
            item.moveTo(RegionalVendorSpendMilestoneStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalVendorSpendMilestoneStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("code-478", "name-414");
        item.setStatus(RegionalVendorSpendMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalVendorSpendMilestoneStatus.REQUESTED), "move");
    }
}
