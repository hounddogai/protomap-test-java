package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateMetricTest {
    @Test
    void startsInPlanned() {
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("code-129", "name-24");
        assertEquals(DefaultTemplateMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("code-129", "name-24");
        try {
            item.moveTo(DefaultTemplateMetricStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTemplateMetricStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("code-129", "name-24");
        item.setStatus(DefaultTemplateMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTemplateMetricStatus.PLANNED), "move");
    }
}
