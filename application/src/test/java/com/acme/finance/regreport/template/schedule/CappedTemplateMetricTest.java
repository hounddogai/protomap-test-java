package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedTemplateMetricTest {
    @Test
    void startsInOpen() {
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("code-136", "name-995");
        assertEquals(CappedTemplateMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("code-136", "name-995");
        try {
            item.moveTo(CappedTemplateMetricStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedTemplateMetricStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("code-136", "name-995");
        item.setStatus(CappedTemplateMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedTemplateMetricStatus.OPEN), "move");
    }
}
