package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendEntryTest {
    @Test
    void startsInRequested() {
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("code-738", "label-677");
        assertEquals(VendorSpendEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("code-738", "label-677");
        try {
            item.moveTo(VendorSpendEntryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendEntryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("code-738", "label-677");
        item.setStatus(VendorSpendEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendEntryStatus.REQUESTED), "move");
    }
}
