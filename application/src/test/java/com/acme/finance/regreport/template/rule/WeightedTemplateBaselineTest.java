package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedTemplateBaselineTest {
    @Test
    void startsInPlanned() {
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("code-149", "label-277");
        assertEquals(WeightedTemplateBaselineStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("code-149", "label-277");
        try {
            item.moveTo(WeightedTemplateBaselineStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedTemplateBaselineStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("code-149", "label-277");
        item.setStatus(WeightedTemplateBaselineStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedTemplateBaselineStatus.PLANNED), "move");
    }
}
