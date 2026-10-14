package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVendorSpendThresholdTest {
    @Test
    void startsInCreated() {
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("code-509", "name-938");
        assertEquals(ManualVendorSpendThresholdStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("code-509", "name-938");
        try {
            item.moveTo(ManualVendorSpendThresholdStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualVendorSpendThresholdStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("code-509", "name-938");
        item.setStatus(ManualVendorSpendThresholdStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualVendorSpendThresholdStatus.CREATED), "move");
    }
}
