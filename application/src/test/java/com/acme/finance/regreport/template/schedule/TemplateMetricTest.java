package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateMetricTest {
    @Test
    void startsInPlanned() {
        TemplateMetric item = TemplateMetrics.newTemplateMetric("code-740", "name-101");
        assertEquals(TemplateMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        TemplateMetric item = TemplateMetrics.newTemplateMetric("code-740", "name-101");
        try {
            item.moveTo(TemplateMetricStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateMetricStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TemplateMetric item = TemplateMetrics.newTemplateMetric("code-740", "name-101");
        item.setStatus(TemplateMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateMetricStatus.PLANNED), "move");
    }
}
