package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateEstimateTest {
    @Test
    void startsInDraft() {
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("code-413", "name-330");
        assertEquals(DefaultTemplateEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("code-413", "name-330");
        try {
            item.moveTo(DefaultTemplateEstimateStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTemplateEstimateStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("code-413", "name-330");
        item.setStatus(DefaultTemplateEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTemplateEstimateStatus.DRAFT), "move");
    }
}
