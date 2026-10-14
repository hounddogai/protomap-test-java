package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendPreferenceTest {
    @Test
    void startsInIdle() {
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("code-570", "name-277");
        assertEquals(VendorSpendPreferenceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("code-570", "name-277");
        try {
            item.moveTo(VendorSpendPreferenceStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendPreferenceStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("code-570", "name-277");
        item.setStatus(VendorSpendPreferenceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendPreferenceStatus.IDLE), "move");
    }
}
