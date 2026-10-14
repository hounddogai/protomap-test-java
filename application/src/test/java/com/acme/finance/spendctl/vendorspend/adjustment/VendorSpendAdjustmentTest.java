package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendAdjustmentTest {
    @Test
    void startsInDraft() {
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("code-321", "title-272");
        assertEquals(VendorSpendAdjustmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("code-321", "title-272");
        try {
            item.moveTo(VendorSpendAdjustmentStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendAdjustmentStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("code-321", "title-272");
        item.setStatus(VendorSpendAdjustmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendAdjustmentStatus.DRAFT), "move");
    }
}
