package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendThresholdTest {
    @Test
    void startsInCreated() {
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("code-12", "label-256");
        assertEquals(GlobalVendorSpendThresholdStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("code-12", "label-256");
        try {
            item.moveTo(GlobalVendorSpendThresholdStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalVendorSpendThresholdStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("code-12", "label-256");
        item.setStatus(GlobalVendorSpendThresholdStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalVendorSpendThresholdStatus.CREATED), "move");
    }
}
