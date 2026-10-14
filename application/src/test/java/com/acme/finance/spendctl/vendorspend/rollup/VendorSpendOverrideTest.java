package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendOverrideTest {
    @Test
    void startsInDraft() {
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("code-703", "name-476");
        assertEquals(VendorSpendOverrideStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("code-703", "name-476");
        try {
            item.moveTo(VendorSpendOverrideStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendOverrideStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("code-703", "name-476");
        item.setStatus(VendorSpendOverrideStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendOverrideStatus.DRAFT), "move");
    }
}
