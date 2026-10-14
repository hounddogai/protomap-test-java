package com.acme.finance.spendctl.vendorspend.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendExceptionTest {
    @Test
    void startsInIdle() {
        VendorSpendException item = VendorSpendExceptions.newVendorSpendException("code-444", "name-697");
        assertEquals(VendorSpendExceptionStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        VendorSpendException item = VendorSpendExceptions.newVendorSpendException("code-444", "name-697");
        try {
            item.moveTo(VendorSpendExceptionStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendExceptionStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        VendorSpendException item = VendorSpendExceptions.newVendorSpendException("code-444", "name-697");
        item.setStatus(VendorSpendExceptionStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendExceptionStatus.IDLE), "move");
    }
}
