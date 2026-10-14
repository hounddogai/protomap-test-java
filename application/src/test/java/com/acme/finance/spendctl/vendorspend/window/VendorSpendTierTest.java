package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendTierTest {
    @Test
    void startsInOpen() {
        VendorSpendTier item = VendorSpendTiers.newVendorSpendTier("code-192", "title-312");
        assertEquals(VendorSpendTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        VendorSpendTier item = VendorSpendTiers.newVendorSpendTier("code-192", "title-312");
        try {
            item.moveTo(VendorSpendTierStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendTierStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        VendorSpendTier item = VendorSpendTiers.newVendorSpendTier("code-192", "title-312");
        item.setStatus(VendorSpendTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendTierStatus.OPEN), "move");
    }
}
