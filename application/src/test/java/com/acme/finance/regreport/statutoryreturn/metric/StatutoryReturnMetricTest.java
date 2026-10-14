package com.acme.finance.regreport.statutoryreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnMetricTest {
    @Test
    void startsInCreated() {
        StatutoryReturnMetric item = StatutoryReturnMetrics.newStatutoryReturnMetric("code-240", "title-605");
        assertEquals(StatutoryReturnMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        StatutoryReturnMetric item = StatutoryReturnMetrics.newStatutoryReturnMetric("code-240", "title-605");
        try {
            item.moveTo(StatutoryReturnMetricStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnMetricStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StatutoryReturnMetric item = StatutoryReturnMetrics.newStatutoryReturnMetric("code-240", "title-605");
        item.setStatus(StatutoryReturnMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnMetricStatus.CREATED), "move");
    }
}
