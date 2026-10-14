package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationSegmentTest {
    @Test
    void startsInProposed() {
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("code-762", "title-268");
        assertEquals(LegacyPerformanceObligationSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("code-762", "title-268");
        try {
            item.moveTo(LegacyPerformanceObligationSegmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPerformanceObligationSegmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("code-762", "title-268");
        item.setStatus(LegacyPerformanceObligationSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPerformanceObligationSegmentStatus.PROPOSED), "move");
    }
}
