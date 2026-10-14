package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingMetricTest {
    @Test
    void startsInNew() {
        FilingMetric item = FilingMetrics.newFilingMetric("code-472", "name-536");
        assertEquals(FilingMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FilingMetric item = FilingMetrics.newFilingMetric("code-472", "name-536");
        try {
            item.moveTo(FilingMetricStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingMetricStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingMetric item = FilingMetrics.newFilingMetric("code-472", "name-536");
        item.setStatus(FilingMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingMetricStatus.NEW), "move");
    }
}
