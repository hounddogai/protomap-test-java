package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotSegmentTest {
    @Test
    void startsInCreated() {
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("code-152", "title-866");
        assertEquals(PendingTaxLotSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("code-152", "title-866");
        try {
            item.moveTo(PendingTaxLotSegmentStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingTaxLotSegmentStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("code-152", "title-866");
        item.setStatus(PendingTaxLotSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingTaxLotSegmentStatus.CREATED), "move");
    }
}
