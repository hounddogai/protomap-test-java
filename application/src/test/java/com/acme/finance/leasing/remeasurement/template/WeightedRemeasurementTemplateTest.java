package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementTemplateTest {
    @Test
    void startsInDraft() {
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("code-851", "label-789");
        assertEquals(WeightedRemeasurementTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("code-851", "label-789");
        try {
            item.moveTo(WeightedRemeasurementTemplateStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedRemeasurementTemplateStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("code-851", "label-789");
        item.setStatus(WeightedRemeasurementTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedRemeasurementTemplateStatus.DRAFT), "move");
    }
}
