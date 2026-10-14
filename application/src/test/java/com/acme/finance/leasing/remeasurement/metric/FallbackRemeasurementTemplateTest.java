package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementTemplateTest {
    @Test
    void startsInOpen() {
        FallbackRemeasurementTemplate item = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate("code-671", "label-987");
        assertEquals(FallbackRemeasurementTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        FallbackRemeasurementTemplate item = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate("code-671", "label-987");
        try {
            item.moveTo(FallbackRemeasurementTemplateStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackRemeasurementTemplateStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackRemeasurementTemplate item = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate("code-671", "label-987");
        item.setStatus(FallbackRemeasurementTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackRemeasurementTemplateStatus.OPEN), "move");
    }
}
