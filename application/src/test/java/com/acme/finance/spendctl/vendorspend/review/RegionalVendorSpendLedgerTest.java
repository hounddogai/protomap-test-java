package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendLedgerTest {
    @Test
    void startsInIdle() {
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("code-713", "name-423");
        assertEquals(RegionalVendorSpendLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("code-713", "name-423");
        try {
            item.moveTo(RegionalVendorSpendLedgerStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalVendorSpendLedgerStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("code-713", "name-423");
        item.setStatus(RegionalVendorSpendLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalVendorSpendLedgerStatus.IDLE), "move");
    }
}
