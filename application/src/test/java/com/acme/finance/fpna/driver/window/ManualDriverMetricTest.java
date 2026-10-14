package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDriverMetricTest {
    @Test
    void startsInPlanned() {
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("code-157", "label-605");
        assertEquals(ManualDriverMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("code-157", "label-605");
        try {
            item.moveTo(ManualDriverMetricStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualDriverMetricStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("code-157", "label-605");
        item.setStatus(ManualDriverMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualDriverMetricStatus.PLANNED), "move");
    }
}
