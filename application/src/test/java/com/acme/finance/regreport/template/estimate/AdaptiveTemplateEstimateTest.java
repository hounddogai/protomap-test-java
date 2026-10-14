package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateTest {
    @Test
    void startsInNew() {
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("code-904", "name-620");
        assertEquals(AdaptiveTemplateEstimateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("code-904", "name-620");
        try {
            item.moveTo(AdaptiveTemplateEstimateStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveTemplateEstimateStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("code-904", "name-620");
        item.setStatus(AdaptiveTemplateEstimateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveTemplateEstimateStatus.NEW), "move");
    }
}
