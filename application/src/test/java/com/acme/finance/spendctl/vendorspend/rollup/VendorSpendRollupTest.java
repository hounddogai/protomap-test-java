package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendRollupTest {
    @Test
    void startsInCreated() {
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("code-382", "name-382");
        assertEquals(VendorSpendRollupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("code-382", "name-382");
        try {
            item.moveTo(VendorSpendRollupStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendRollupStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("code-382", "name-382");
        item.setStatus(VendorSpendRollupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendRollupStatus.CREATED), "move");
    }
}
