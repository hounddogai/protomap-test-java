package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendVarianceTest {
    @Test
    void startsInPlanned() {
        VendorSpendVariance item = VendorSpendVariances.newVendorSpendVariance("code-418", "name-461");
        assertEquals(VendorSpendVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        VendorSpendVariance item = VendorSpendVariances.newVendorSpendVariance("code-418", "name-461");
        try {
            item.moveTo(VendorSpendVarianceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendVarianceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        VendorSpendVariance item = VendorSpendVariances.newVendorSpendVariance("code-418", "name-461");
        item.setStatus(VendorSpendVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendVarianceStatus.PLANNED), "move");
    }
}
