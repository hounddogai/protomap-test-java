package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxLotSegmentTest {
    @Test
    void startsInCreated() {
        LegacyTaxLotSegment item = LegacyTaxLotSegments.newLegacyTaxLotSegment("code-803", "title-939");
        assertEquals(LegacyTaxLotSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        LegacyTaxLotSegment item = LegacyTaxLotSegments.newLegacyTaxLotSegment("code-803", "title-939");
        try {
            item.moveTo(LegacyTaxLotSegmentStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyTaxLotSegmentStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyTaxLotSegment item = LegacyTaxLotSegments.newLegacyTaxLotSegment("code-803", "title-939");
        item.setStatus(LegacyTaxLotSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyTaxLotSegmentStatus.CREATED), "move");
    }
}
