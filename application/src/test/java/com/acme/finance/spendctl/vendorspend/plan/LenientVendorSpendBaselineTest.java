package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVendorSpendBaselineTest {
    @Test
    void startsInCreated() {
        LenientVendorSpendBaseline item = LenientVendorSpendBaselines.newLenientVendorSpendBaseline("code-666", "label-969");
        assertEquals(LenientVendorSpendBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        LenientVendorSpendBaseline item = LenientVendorSpendBaselines.newLenientVendorSpendBaseline("code-666", "label-969");
        try {
            item.moveTo(LenientVendorSpendBaselineStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientVendorSpendBaselineStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientVendorSpendBaseline item = LenientVendorSpendBaselines.newLenientVendorSpendBaseline("code-666", "label-969");
        item.setStatus(LenientVendorSpendBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientVendorSpendBaselineStatus.CREATED), "move");
    }
}
