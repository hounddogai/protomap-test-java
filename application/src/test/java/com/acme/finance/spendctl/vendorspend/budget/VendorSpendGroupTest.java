package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendGroupTest {
    @Test
    void startsInNew() {
        VendorSpendGroup item = VendorSpendGroups.newVendorSpendGroup("code-184", "title-449");
        assertEquals(VendorSpendGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        VendorSpendGroup item = VendorSpendGroups.newVendorSpendGroup("code-184", "title-449");
        try {
            item.moveTo(VendorSpendGroupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendGroupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VendorSpendGroup item = VendorSpendGroups.newVendorSpendGroup("code-184", "title-449");
        item.setStatus(VendorSpendGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendGroupStatus.NEW), "move");
    }
}
