package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRemeasurementMetricTest {
    @Test
    void startsInProposed() {
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("code-753", "name-432");
        assertEquals(TieredRemeasurementMetricStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("code-753", "name-432");
        try {
            item.moveTo(TieredRemeasurementMetricStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredRemeasurementMetricStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("code-753", "name-432");
        item.setStatus(TieredRemeasurementMetricStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredRemeasurementMetricStatus.PROPOSED), "move");
    }
}
