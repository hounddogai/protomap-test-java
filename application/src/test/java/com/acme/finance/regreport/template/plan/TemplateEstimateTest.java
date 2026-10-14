package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateEstimateTest {
    @Test
    void startsInPlanned() {
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("code-738", "label-966");
        assertEquals(TemplateEstimateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("code-738", "label-966");
        try {
            item.moveTo(TemplateEstimateStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateEstimateStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("code-738", "label-966");
        item.setStatus(TemplateEstimateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateEstimateStatus.PLANNED), "move");
    }
}
