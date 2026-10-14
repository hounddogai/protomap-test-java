package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingMetricTest {
    @Test
    void startsInOpen() {
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("code-196", "name-983");
        assertEquals(WithholdingMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("code-196", "name-983");
        try {
            item.moveTo(WithholdingMetricStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingMetricStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("code-196", "name-983");
        item.setStatus(WithholdingMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingMetricStatus.OPEN), "move");
    }
}
