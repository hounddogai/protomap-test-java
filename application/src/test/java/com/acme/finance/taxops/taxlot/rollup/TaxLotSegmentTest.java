package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotSegmentTest {
    @Test
    void startsInCreated() {
        TaxLotSegment item = TaxLotSegments.newTaxLotSegment("code-114", "label-793");
        assertEquals(TaxLotSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TaxLotSegment item = TaxLotSegments.newTaxLotSegment("code-114", "label-793");
        try {
            item.moveTo(TaxLotSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TaxLotSegment item = TaxLotSegments.newTaxLotSegment("code-114", "label-793");
        item.setStatus(TaxLotSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotSegmentStatus.CREATED), "move");
    }
}
