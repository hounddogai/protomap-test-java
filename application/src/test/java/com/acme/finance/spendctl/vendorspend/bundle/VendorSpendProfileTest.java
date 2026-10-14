package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendProfileTest {
    @Test
    void startsInProposed() {
        VendorSpendProfile item = VendorSpendProfiles.newVendorSpendProfile("code-732", "title-449");
        assertEquals(VendorSpendProfileStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        VendorSpendProfile item = VendorSpendProfiles.newVendorSpendProfile("code-732", "title-449");
        try {
            item.moveTo(VendorSpendProfileStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendProfileStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        VendorSpendProfile item = VendorSpendProfiles.newVendorSpendProfile("code-732", "title-449");
        item.setStatus(VendorSpendProfileStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendProfileStatus.PROPOSED), "move");
    }
}
