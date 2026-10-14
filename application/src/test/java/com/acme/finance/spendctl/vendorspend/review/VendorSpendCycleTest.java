package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendCycleTest {
    @Test
    void startsInDraft() {
        VendorSpendCycle item = VendorSpendCycles.newVendorSpendCycle("code-300", "label-28");
        assertEquals(VendorSpendCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        VendorSpendCycle item = VendorSpendCycles.newVendorSpendCycle("code-300", "label-28");
        try {
            item.moveTo(VendorSpendCycleStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendCycleStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        VendorSpendCycle item = VendorSpendCycles.newVendorSpendCycle("code-300", "label-28");
        item.setStatus(VendorSpendCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendCycleStatus.DRAFT), "move");
    }
}
