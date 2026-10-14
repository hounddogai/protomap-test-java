package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendWindowTest {
    @Test
    void startsInIdle() {
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("code-427", "title-441");
        assertEquals(VendorSpendWindowStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("code-427", "title-441");
        try {
            item.moveTo(VendorSpendWindowStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendWindowStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("code-427", "title-441");
        item.setStatus(VendorSpendWindowStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendWindowStatus.IDLE), "move");
    }
}
