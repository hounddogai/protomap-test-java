package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredVendorSpendThresholdTest {
    @Test
    void startsInIdle() {
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("code-579", "name-729");
        assertEquals(TieredVendorSpendThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("code-579", "name-729");
        try {
            item.moveTo(TieredVendorSpendThresholdStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredVendorSpendThresholdStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("code-579", "name-729");
        item.setStatus(TieredVendorSpendThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredVendorSpendThresholdStatus.IDLE), "move");
    }
}
