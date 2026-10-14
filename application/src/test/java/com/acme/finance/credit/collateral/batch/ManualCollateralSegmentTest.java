package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCollateralSegmentTest {
    @Test
    void startsInRequested() {
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("code-403", "title-95");
        assertEquals(ManualCollateralSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("code-403", "title-95");
        try {
            item.moveTo(ManualCollateralSegmentStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualCollateralSegmentStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("code-403", "title-95");
        item.setStatus(ManualCollateralSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualCollateralSegmentStatus.REQUESTED), "move");
    }
}
