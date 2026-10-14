package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallMetricTest {
    @Test
    void startsInRequested() {
        CapitalCallMetric item = CapitalCallMetrics.newCapitalCallMetric("code-705", "label-9");
        assertEquals(CapitalCallMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CapitalCallMetric item = CapitalCallMetrics.newCapitalCallMetric("code-705", "label-9");
        try {
            item.moveTo(CapitalCallMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CapitalCallMetric item = CapitalCallMetrics.newCapitalCallMetric("code-705", "label-9");
        item.setStatus(CapitalCallMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallMetricStatus.REQUESTED), "move");
    }
}
