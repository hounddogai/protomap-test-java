package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedValidationTemplateTest {
    @Test
    void startsInCreated() {
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("code-577", "title-775");
        assertEquals(WeightedValidationTemplateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("code-577", "title-775");
        try {
            item.moveTo(WeightedValidationTemplateStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedValidationTemplateStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("code-577", "title-775");
        item.setStatus(WeightedValidationTemplateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedValidationTemplateStatus.CREATED), "move");
    }
}
