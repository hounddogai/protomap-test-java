package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastSegmentTest {
    @Test
    void startsInOpen() {
        ForecastSegment item = ForecastSegments.newForecastSegment("code-838", "label-634");
        assertEquals(ForecastSegmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ForecastSegment item = ForecastSegments.newForecastSegment("code-838", "label-634");
        try {
            item.moveTo(ForecastSegmentStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastSegmentStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ForecastSegment item = ForecastSegments.newForecastSegment("code-838", "label-634");
        item.setStatus(ForecastSegmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastSegmentStatus.OPEN), "move");
    }
}
