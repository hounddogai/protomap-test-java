package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantMetricTest {
    @Test
    void startsInNew() {
        CovenantMetric item = CovenantMetrics.newCovenantMetric("code-78", "name-580");
        assertEquals(CovenantMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CovenantMetric item = CovenantMetrics.newCovenantMetric("code-78", "name-580");
        try {
            item.moveTo(CovenantMetricStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantMetricStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CovenantMetric item = CovenantMetrics.newCovenantMetric("code-78", "name-580");
        item.setStatus(CovenantMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantMetricStatus.NEW), "move");
    }
}
