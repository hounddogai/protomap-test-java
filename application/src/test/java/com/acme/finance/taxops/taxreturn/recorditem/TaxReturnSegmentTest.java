package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnSegmentTest {
    @Test
    void startsInPlanned() {
        TaxReturnSegment item = TaxReturnSegments.newTaxReturnSegment("code-859", "name-561");
        assertEquals(TaxReturnSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        TaxReturnSegment item = TaxReturnSegments.newTaxReturnSegment("code-859", "name-561");
        try {
            item.moveTo(TaxReturnSegmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnSegmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TaxReturnSegment item = TaxReturnSegments.newTaxReturnSegment("code-859", "name-561");
        item.setStatus(TaxReturnSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnSegmentStatus.PLANNED), "move");
    }
}
