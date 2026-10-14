package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementMetricTest {
    @Test
    void startsInOpen() {
        RemeasurementMetric item = RemeasurementMetrics.newRemeasurementMetric("code-465", "name-156");
        assertEquals(RemeasurementMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RemeasurementMetric item = RemeasurementMetrics.newRemeasurementMetric("code-465", "name-156");
        try {
            item.moveTo(RemeasurementMetricStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementMetricStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RemeasurementMetric item = RemeasurementMetrics.newRemeasurementMetric("code-465", "name-156");
        item.setStatus(RemeasurementMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementMetricStatus.OPEN), "move");
    }
}
