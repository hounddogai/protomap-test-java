package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendSegmentTest {
    @Test
    void startsInProposed() {
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("code-394", "label-112");
        assertEquals(VendorSpendSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("code-394", "label-112");
        try {
            item.moveTo(VendorSpendSegmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendSegmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("code-394", "label-112");
        item.setStatus(VendorSpendSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendSegmentStatus.PROPOSED), "move");
    }
}
