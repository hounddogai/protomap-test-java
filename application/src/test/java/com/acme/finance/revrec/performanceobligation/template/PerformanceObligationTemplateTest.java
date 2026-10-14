package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationTemplateTest {
    @Test
    void startsInOpen() {
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("code-311", "label-660");
        assertEquals(PerformanceObligationTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("code-311", "label-660");
        try {
            item.moveTo(PerformanceObligationTemplateStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationTemplateStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("code-311", "label-660");
        item.setStatus(PerformanceObligationTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationTemplateStatus.OPEN), "move");
    }
}
