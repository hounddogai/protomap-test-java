package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverMetricTest {
    @Test
    void startsInDraft() {
        DriverMetric item = DriverMetrics.newDriverMetric("code-403", "title-15");
        assertEquals(DriverMetricStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DriverMetric item = DriverMetrics.newDriverMetric("code-403", "title-15");
        try {
            item.moveTo(DriverMetricStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverMetricStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DriverMetric item = DriverMetrics.newDriverMetric("code-403", "title-15");
        item.setStatus(DriverMetricStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverMetricStatus.DRAFT), "move");
    }
}
