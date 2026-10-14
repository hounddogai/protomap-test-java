package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationSegmentTest {
    @Test
    void startsInPlanned() {
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("code-17", "name-137");
        assertEquals(TieredPerformanceObligationSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("code-17", "name-137");
        try {
            item.moveTo(TieredPerformanceObligationSegmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPerformanceObligationSegmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("code-17", "name-137");
        item.setStatus(TieredPerformanceObligationSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPerformanceObligationSegmentStatus.PLANNED), "move");
    }
}
