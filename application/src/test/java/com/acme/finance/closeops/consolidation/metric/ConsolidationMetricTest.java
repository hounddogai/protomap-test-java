package com.acme.finance.closeops.consolidation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationMetricTest {
    @Test
    void startsInOpen() {
        ConsolidationMetric item = ConsolidationMetrics.newConsolidationMetric("code-194", "title-324");
        assertEquals(ConsolidationMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ConsolidationMetric item = ConsolidationMetrics.newConsolidationMetric("code-194", "title-324");
        try {
            item.moveTo(ConsolidationMetricStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationMetricStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ConsolidationMetric item = ConsolidationMetrics.newConsolidationMetric("code-194", "title-324");
        item.setStatus(ConsolidationMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationMetricStatus.OPEN), "move");
    }
}
