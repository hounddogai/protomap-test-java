package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendMappingTest {
    @Test
    void startsInNew() {
        VendorSpendMapping item = VendorSpendMappings.newVendorSpendMapping("code-310", "name-563");
        assertEquals(VendorSpendMappingStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        VendorSpendMapping item = VendorSpendMappings.newVendorSpendMapping("code-310", "name-563");
        try {
            item.moveTo(VendorSpendMappingStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendMappingStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VendorSpendMapping item = VendorSpendMappings.newVendorSpendMapping("code-310", "name-563");
        item.setStatus(VendorSpendMappingStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendMappingStatus.NEW), "move");
    }
}
