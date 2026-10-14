package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCollateralSegmentTest {
    @Test
    void startsInRequested() {
        PendingCollateralSegment item = PendingCollateralSegments.newPendingCollateralSegment("code-381", "name-985");
        assertEquals(PendingCollateralSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingCollateralSegment item = PendingCollateralSegments.newPendingCollateralSegment("code-381", "name-985");
        try {
            item.moveTo(PendingCollateralSegmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCollateralSegmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingCollateralSegment item = PendingCollateralSegments.newPendingCollateralSegment("code-381", "name-985");
        item.setStatus(PendingCollateralSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCollateralSegmentStatus.REQUESTED), "move");
    }
}
