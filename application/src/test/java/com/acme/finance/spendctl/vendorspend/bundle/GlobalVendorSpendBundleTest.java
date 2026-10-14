package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendBundleTest {
    @Test
    void startsInDraft() {
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("code-615", "title-560");
        assertEquals(GlobalVendorSpendBundleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("code-615", "title-560");
        try {
            item.moveTo(GlobalVendorSpendBundleStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalVendorSpendBundleStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("code-615", "title-560");
        item.setStatus(GlobalVendorSpendBundleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalVendorSpendBundleStatus.DRAFT), "move");
    }
}
