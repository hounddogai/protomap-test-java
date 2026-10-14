package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedExposureTemplateTest {
    @Test
    void startsInDraft() {
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("code-185", "label-720");
        assertEquals(WeightedExposureTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("code-185", "label-720");
        try {
            item.moveTo(WeightedExposureTemplateStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedExposureTemplateStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("code-185", "label-720");
        item.setStatus(WeightedExposureTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedExposureTemplateStatus.DRAFT), "move");
    }
}
