package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBaselineTest {
    @Test
    void startsInRequested() {
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("code-178", "label-334");
        assertEquals(VendorSpendBaselineStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("code-178", "label-334");
        try {
            item.moveTo(VendorSpendBaselineStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendBaselineStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("code-178", "label-334");
        item.setStatus(VendorSpendBaselineStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendBaselineStatus.REQUESTED), "move");
    }
}
