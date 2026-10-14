package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBundleTest {
    @Test
    void startsInProposed() {
        VendorSpendBundle item = VendorSpendBundles.newVendorSpendBundle("code-929", "name-290");
        assertEquals(VendorSpendBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        VendorSpendBundle item = VendorSpendBundles.newVendorSpendBundle("code-929", "name-290");
        try {
            item.moveTo(VendorSpendBundleStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendBundleStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        VendorSpendBundle item = VendorSpendBundles.newVendorSpendBundle("code-929", "name-290");
        item.setStatus(VendorSpendBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendBundleStatus.PROPOSED), "move");
    }
}
