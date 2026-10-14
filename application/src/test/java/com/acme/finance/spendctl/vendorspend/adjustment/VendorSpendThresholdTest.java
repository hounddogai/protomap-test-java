package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendThresholdTest {
    @Test
    void startsInPlanned() {
        VendorSpendThreshold item = VendorSpendThresholds.newVendorSpendThreshold("code-466", "name-513");
        assertEquals(VendorSpendThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        VendorSpendThreshold item = VendorSpendThresholds.newVendorSpendThreshold("code-466", "name-513");
        try {
            item.moveTo(VendorSpendThresholdStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendThresholdStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        VendorSpendThreshold item = VendorSpendThresholds.newVendorSpendThreshold("code-466", "name-513");
        item.setStatus(VendorSpendThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendThresholdStatus.PLANNED), "move");
    }
}
