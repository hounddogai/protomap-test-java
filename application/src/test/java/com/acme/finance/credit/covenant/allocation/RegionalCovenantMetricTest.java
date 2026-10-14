package com.acme.finance.credit.covenant.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCovenantMetricTest {
    @Test
    void startsInPlanned() {
        RegionalCovenantMetric item = RegionalCovenantMetrics.newRegionalCovenantMetric("code-947", "title-696");
        assertEquals(RegionalCovenantMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RegionalCovenantMetric item = RegionalCovenantMetrics.newRegionalCovenantMetric("code-947", "title-696");
        try {
            item.moveTo(RegionalCovenantMetricStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalCovenantMetricStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalCovenantMetric item = RegionalCovenantMetrics.newRegionalCovenantMetric("code-947", "title-696");
        item.setStatus(RegionalCovenantMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalCovenantMetricStatus.PLANNED), "move");
    }
}
