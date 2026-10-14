package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastSegmentTest {
    @Test
    void startsInProposed() {
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("code-497", "label-131");
        assertEquals(WeightedForecastSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("code-497", "label-131");
        try {
            item.moveTo(WeightedForecastSegmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedForecastSegmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("code-497", "label-131");
        item.setStatus(WeightedForecastSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedForecastSegmentStatus.PROPOSED), "move");
    }
}
