package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralSegmentTest {
    @Test
    void startsInCreated() {
        CollateralSegment item = CollateralSegments.newCollateralSegment("code-98", "title-6");
        assertEquals(CollateralSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CollateralSegment item = CollateralSegments.newCollateralSegment("code-98", "title-6");
        try {
            item.moveTo(CollateralSegmentStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralSegmentStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CollateralSegment item = CollateralSegments.newCollateralSegment("code-98", "title-6");
        item.setStatus(CollateralSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralSegmentStatus.CREATED), "move");
    }
}
