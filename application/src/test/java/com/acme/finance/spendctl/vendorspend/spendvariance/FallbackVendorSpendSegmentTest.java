package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentTest {
    @Test
    void startsInIdle() {
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("code-644", "label-713");
        assertEquals(FallbackVendorSpendSegmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("code-644", "label-713");
        try {
            item.moveTo(FallbackVendorSpendSegmentStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackVendorSpendSegmentStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("code-644", "label-713");
        item.setStatus(FallbackVendorSpendSegmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackVendorSpendSegmentStatus.IDLE), "move");
    }
}
